const { randomInt, randomUUID } = require('node:crypto');
const { test, expect } = require('@playwright/test');

const variant = 'IP14PM-8-256-BLACK - iPhone 14 Pro Max';

test.use({ baseURL: process.env.BASE_URL || 'http://localhost:3002' });

async function signIn(page) {
  await page.goto('/login');
  await page.locator('#username').fill('admin');
  await page.locator('#password').fill('123456');
  await page.getByRole('button', { name: 'Vào hệ thống' }).click();
  await expect(page).toHaveURL(/\/dashboard$/);
}

function tableRow(page, table, key) {
  return page.getByRole('table', { name: table }).getByRole('row').filter({
    has: page.getByRole('cell', { name: key, exact: true }),
  });
}

async function verifyInventory(page, imei, status) {
  await page.goto('/products');
  await page.locator('#inventory-search').fill(imei);
  await expect(tableRow(page, 'Danh sách IMEI trong kho', imei)
    .getByRole('cell', { name: status, exact: true })).toBeVisible();
}

test('admin can sign in and open the dashboard', async ({ page }) => {
  await signIn(page);
});

test('import an IMEI, reject a mixed invalid sale, then export the valid IMEI', async ({ page }) => {
  const id = randomUUID().split('-')[0];
  const importCode = `PW-IN-${id}`;
  const exportCode = `PW-OUT-${id}`;
  const imei = String(randomInt(86000000000000, 86999999999999)) + '0';
  const unknownImei = `${imei.slice(0, -1)}1`;

  await signIn(page);
  await page.goto('/imports');
  await page.locator('#import-code').fill(importCode);
  await page.locator('#import-supplier').selectOption({ label: 'Apple Việt Nam' });
  await page.locator('#import-variant-0').selectOption({ label: variant });
  await page.locator('#import-unit-cost-0').fill('15000000');
  await page.locator('#import-imeis-0').fill(imei);
  await page.getByRole('button', { name: 'Lưu phiếu nhập' }).click();
  await expect(tableRow(page, 'Danh sách phiếu nhập kho', importCode)).toBeVisible();
  await verifyInventory(page, imei, 'Còn trong kho');

  await page.goto('/exports');
  await page.locator('#export-code').fill(exportCode);
  await page.locator('#export-customer').selectOption({ label: 'Nguyễn Văn A' });
  await page.locator('#export-variant-0').selectOption({ label: variant });
  await page.locator('#export-unit-price-0').fill('20000000');
  await page.locator('#export-imeis-0').fill(`${imei}\n${unknownImei}`);
  await page.getByRole('button', { name: 'Lưu phiếu xuất' }).click();
  await expect(page.getByRole('alert')).toContainText(unknownImei);
  await expect(tableRow(page, 'Danh sách phiếu xuất kho', exportCode)).toHaveCount(0);

  await page.locator('#export-imeis-0').fill(imei);
  await page.getByRole('button', { name: 'Lưu phiếu xuất' }).click();
  await expect(tableRow(page, 'Danh sách phiếu xuất kho', exportCode)).toBeVisible();
  await expect(page.getByRole('alert')).not.toContainText(unknownImei);
  await verifyInventory(page, imei, 'Đã bán');
});
