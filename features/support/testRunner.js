import { chromium } from 'playwright';
import { strict as assert } from 'assert';

export class TestRunner {
  constructor({ headless = false, channel = 'chrome' } = {}) {
    this.headless = headless;
    this.channel = channel;
    this.browser = null;
    this.context = null;
    this.page = null;
  }

  async init() {
    this.browser = await chromium.launch({ headless: this.headless, channel: this.channel });
    this.context = await this.browser.newContext();
    this.page = await this.context.newPage();
  }

  async close() {
    if (this.page) await this.page.close();
    if (this.context) await this.context.close();
    if (this.browser) await this.browser.close();
  }

  async openHomePage() {
    await this.page.goto('https://demoqa.com/');
  }

  async navigateToAlertsSection() {
    await this.page.locator('div.card-body h5', { hasText: 'Elements' }).click();
    await this.page.goBack();
    await this.page.locator('div.card-body h5', { hasText: 'Alerts, Frame & Windows' }).click();
    await this.page.locator('li span', { hasText: 'Alerts' }).click();
    await assert.strictEqual(await this.page.locator('.main-header').textContent(), 'Alerts');
  }

  async acceptSimpleAlert() {
    await this._handleDialog('accept');
    await this.page.click('#alertButton');
  }

  async acceptTimedAlert() {
    await this._handleDialog('accept');
    await this.page.click('#timerAlertButton');
  }

  async acceptConfirmAlert() {
    await this._handleDialog('accept');
    await this.page.click('#confirmButton');
  }

  async dismissConfirmAlert() {
    await this._handleDialog('dismiss');
    await this.page.click('#confirmButton');
  }

  async enterPromptText(text) {
    await this._handleDialog('accept', text);
    await this.page.click('#promtButton');
  }

  async getConfirmResultText() {
    return this.page.locator('#confirmResult').textContent();
  }

  async getPromptResultText() {
    return this.page.locator('#promptResult').textContent();
  }

  async _handleDialog(action, promptText) {
    this.page.once('dialog', async (dialog) => {
      if (action === 'accept') {
        await dialog.accept(promptText);
      } else {
        await dialog.dismiss();
      }
    });
  }
}
