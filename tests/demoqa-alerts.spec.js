import { test, expect } from '@playwright/test';

test('navigate demoqa alerts page and perform all alert actions', async ({ page }) => {
  await page.goto('https://demoqa.com/');

  // Click the Elements card and validate the page loaded
  await page.locator('div.card-body h5', { hasText: 'Elements' }).click();
  await expect(page).toHaveURL(/.*elements/);

  // Return to the homepage and open Alerts, Frame & Windows
  await page.goBack();
  await expect(page).toHaveURL('https://demoqa.com/');
  await page.locator('div.card-body h5', { hasText: 'Alerts, Frame & Windows' }).click();

  // Open the Alerts section
  await page.locator('li span', { hasText: 'Alerts' }).click();
  await expect(page.locator('.main-header')).toHaveText('Alerts');

  // Perform all alert actions
  await page.once('dialog', (dialog) => dialog.accept());
  await page.click('#alertButton');

  await page.once('dialog', (dialog) => dialog.accept());
  await page.click('#timerAlertButton');

  await page.once('dialog', (dialog) => dialog.accept());
  await page.click('#confirmButton');
  await expect(page.locator('#confirmResult')).toHaveText('You selected Ok');

  await page.once('dialog', (dialog) => dialog.dismiss());
  await page.click('#confirmButton');
  await expect(page.locator('#confirmResult')).toHaveText('You selected Cancel');

  await page.once('dialog', (dialog) => dialog.accept('Playwright'));
  await page.click('#promtButton');
  await expect(page.locator('#promptResult')).toContainText('Playwright');
});
