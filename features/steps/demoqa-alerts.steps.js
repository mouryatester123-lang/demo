import { Given, When, Then, Before, After } from '@cucumber/cucumber';
import { strict as assert } from 'assert';
import { TestRunner } from '../support/testRunner.js';

Before(async function () {
  this.runner = new TestRunner({ headless: false, channel: 'chrome' });
  await this.runner.init();
});

After(async function () {
  await this.runner.close();
});

Given('I open the DemoQA homepage', async function () {
  await this.runner.openHomePage();
});

When('I go to the Alerts section', async function () {
  await this.runner.navigateToAlertsSection();
});

When('I accept the simple alert', async function () {
  await this.runner.acceptSimpleAlert();
});

When('I accept the timed alert', async function () {
  await this.runner.acceptTimedAlert();
});

When('I accept the confirm alert', async function () {
  await this.runner.acceptConfirmAlert();
  await assert.strictEqual(await this.runner.getConfirmResultText(), 'You selected Ok');
});

When('I dismiss the confirm alert', async function () {
  await this.runner.dismissConfirmAlert();
  await assert.strictEqual(await this.runner.getConfirmResultText(), 'You selected Cancel');
});

When('I enter {string} into the prompt alert', async function (text) {
  await this.runner.enterPromptText(text);
});

Then('I should see the prompt result containing {string}', async function (expectedText) {
  const promptText = await this.runner.getPromptResultText();
  assert.ok(promptText.includes(expectedText), `Expected prompt result to contain ${expectedText}, got ${promptText}`);
});
