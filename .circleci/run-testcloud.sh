#!/usr/bin/env bash
set -euo pipefail
umask 077

tunnel_dir=$(mktemp -d)
tunnel_pid=''
tunnel_log="$tunnel_dir/tunnel.log"
xvfb_log="$tunnel_dir/xvfb.log"

cleanup() {
  if [[ -n "$tunnel_pid" ]]; then
    kill "$tunnel_pid" 2>/dev/null || true
    wait "$tunnel_pid" 2>/dev/null || true
  fi
  rm -f "$tunnel_dir/tunnelconfig" "$tunnel_log" "$xvfb_log"
  rmdir "$tunnel_dir" 2>/dev/null || true
}
trap cleanup EXIT

print_diagnostics() {
  while IFS= read -r line; do
    printf '%s\n' "${line//"$KATALON_API_KEY"/[redacted]}"
  done < <(tail -n 30 "$1")
}

cd "$tunnel_dir"
tunnel_args=(--tenant KatalonStudio
  --username "$KATALON_TESTCLOUD_USERNAME"
  --organization-id "$KATALON_TESTCLOUD_ORG_ID"
  --api-key "$KATALON_API_KEY"
  --private-tunnel=true)
if [[ -n "${KATALON_TESTCLOUD_ACCOUNT_ID:-}" ]]; then
  tunnel_args+=(--account-id "$KATALON_TESTCLOUD_ACCOUNT_ID")
fi

if ! /tmp/kt config "${tunnel_args[@]}" > "$tunnel_log" 2>&1; then
  print_diagnostics "$tunnel_log" >&2
  exit 1
fi

if grep -q '^allow_hosts[[:space:]]*=' tunnelconfig; then
  sed -i "s/^allow_hosts[[:space:]]*=.*/allow_hosts = ['pttkpm-ci.test']/" tunnelconfig
else
  printf "\nallow_hosts = ['pttkpm-ci.test']\n" >> tunnelconfig
fi

/tmp/kt start >> "$tunnel_log" 2>&1 &
tunnel_pid=$!
for attempt in {1..45}; do
  if ! kill -0 "$tunnel_pid" 2>/dev/null; then
    break
  fi
  if grep -q 'You can start testing now' "$tunnel_log"; then
    echo 'Katalon TestCloud Tunnel is ready'
    result=0
    xvfb-run --auto-servernum --error-file="$xvfb_log" \
      --server-args="-screen 0 1024x768x24" \
      "$KATALON_KATALON_INSTALL_DIR/katalonc" \
      -projectPath=/tmp/project/PTTKPM_PhoneWarehouse.prj \
      -executionProfile=default \
      -g_BASE_URL=http://pttkpm-ci.test:3000 \
      -testSuitePath="Test Suites/TS_Full_180_SystemSuite" \
      -browserType=TestCloud -testcloudEnvironmentId=2649 -testcloudTunnel=true \
      "-orgID=$KATALON_TESTCLOUD_ORG_ID" "-apiKey=$KATALON_API_KEY" -retry=0 || result=$?
    if [[ "$result" -ne 0 && -s "$xvfb_log" ]]; then
      print_diagnostics "$xvfb_log" >&2
    fi
    exit "$result"
  fi
  sleep 2
done

echo 'Katalon TestCloud Tunnel did not become ready' >&2
print_diagnostics "$tunnel_log" >&2
exit 1
