const { test, expect } = require('@playwright/test');

test('fill automation testing practice form fields', async ({ page }) => {
  await page.goto('https://testautomationpractice.blogspot.com/');

  await page.fill('input[placeholder="Enter Name"]', 'John Doe');
  await page.fill('input[placeholder="Enter EMail"]', 'john.doe@example.com');
  await page.fill('input[placeholder="Enter Phone"]', '5551234567');

  await expect(page.locator('input[placeholder="Enter Name"]')).toHaveValue('John Doe');
  await expect(page.locator('input[placeholder="Enter EMail"]')).toHaveValue('john.doe@example.com');
  await expect(page.locator('input[placeholder="Enter Phone"]')).toHaveValue('5551234567');
});
