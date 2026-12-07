#!/usr/bin/env bash
set -euo pipefail
umask 077

project_dir=/tmp/project
base_url=http://pttkpm-ci.test:3000
org_id="$KATALON_TESTCLOUD_ORG_ID"
project_id="${KATALON_TESTCLOUD_PROJECT_ID:-}"
team_id="${KATALON_TESTCLOUD_TEAM_ID:-}"
if [[ "$org_id" == 3583445 && -z "$project_id" ]]; then
  project_id=3600224
  team_id="${team_id:-3618360}"
fi
if [[ ! "$org_id" =~ ^[1-9][0-9]*$ || ! "$project_id" =~ ^[1-9][0-9]*$ ]]; then
  echo 'Set KATALON_TESTCLOUD_ORG_ID and KATALON_TESTCLOUD_PROJECT_ID to numeric IDs from Katalon' >&2
  exit 1
fi
if [[ -n "$team_id" && ! "$team_id" =~ ^[1-9][0-9]*$ ]]; then
  echo 'KATALON_TESTCLOUD_TEAM_ID must be a numeric ID from Katalon' >&2
  exit 1
fi

curl --noproxy '*' --fail --silent --show-error --max-time 10 "$base_url/api/health" >/dev/null
curl --noproxy '*' --fail --silent --show-error --max-time 10 "$base_url/login" >/dev/null

# Katalon loads the linked project before resolving the TestCloud browser ID.
{
  printf '%s\n' 'analytics.integration.enable=true' 'analytics.onpremise.enable=false'
  printf 'analytics.project={"id":%s,"organizationId":%s,"teamId":%s}\n' \
    "$project_id" "$org_id" "${team_id:-null}"
  if [[ -n "$team_id" ]]; then
    printf 'analytics.team={"id":%s}\n' "$team_id"
  fi
  printf '%s\n' 'analytics.testcloud.integration.enable=true' \
    'analytics.testreport.autoupload.enable=false' 'analytics.testreport.autoupload.manualstop.enable=false'
} > "$project_dir/settings/internal/com.kms.katalon.integration.analytics.properties"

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
  --organization-id "$org_id"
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

# The CI job owns the tunnel lifecycle, including suite shutdown.
if grep -q '^inactive_tunnel_timeout[[:space:]]*=' tunnelconfig; then
  sed -i 's/^inactive_tunnel_timeout[[:space:]]*=.*/inactive_tunnel_timeout = 0/' tunnelconfig
else
  sed -i '1i inactive_tunnel_timeout = 0' tunnelconfig
fi

# Use the HTTPS relay after remote QUIC shutdowns interrupted the suite.
/tmp/kt start --relay-protocol http2 >> "$tunnel_log" 2>&1 &
tunnel_pid=$!
for attempt in {1..45}; do
  if ! kill -0 "$tunnel_pid" 2>/dev/null; then
    break
  fi
  if grep -q 'You can start testing now' "$tunnel_log"; then
    echo 'Katalon TestCloud Tunnel is ready (HTTP/2 relay)'
    result=0
    xvfb-run --auto-servernum --error-file="$xvfb_log" \
      --server-args="-screen 0 1024x768x24" \
      "$KATALON_KATALON_INSTALL_DIR/katalonc" \
      "-projectPath=$project_dir/PTTKPM_PhoneWarehouse.prj" \
      -executionProfile=default \
      "-g_BASE_URL=$base_url" \
      -testSuitePath="Test Suites/TS_Full_180_SystemSuite" \
      "-orgID=$org_id" "-testOpsProjectId=$project_id" \
      -browserType=TestCloud -testcloudEnvironmentId=2649 -testcloudTunnel=true \
      "-apiKey=$KATALON_API_KEY" -retry=0 || result=$?
    if [[ "$result" -ne 0 ]]; then
      if kill -0 "$tunnel_pid" 2>/dev/null; then
        echo 'Katalon Tunnel process is running after suite failure' >&2
      else
        echo 'Katalon Tunnel process exited during the suite' >&2
      fi
      print_diagnostics "$tunnel_log" >&2
      if [[ -s "$xvfb_log" ]]; then
        print_diagnostics "$xvfb_log" >&2
      fi
    fi
    exit "$result"
  fi
  sleep 2
done

echo 'Katalon TestCloud Tunnel did not become ready' >&2
print_diagnostics "$tunnel_log" >&2
exit 1
