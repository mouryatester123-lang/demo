import { test, expect } from '@playwright/test';

test('test1', async ({ page }) => {
  await page.goto('https://testautomationpractice.blogspot.com/#');
  //mouser hover

await page.locator("//button[@class='dropbtn']").hover();

await page.locator("//a[text()='Mobiles']").click();

//drag and drop
await page.dragAndDrop('//div[@id="draggable"]','//div[@id="droppable"]');

//scroll down
await page.mouse.wheel(0,1000);
// Scroll up  500 pixels
    await page.mouse.wheel(0, -500);

//drop down
await page.locator('#country')
          .selectOption({Index:1});
// multiple drop downs

await page.locator('#colors').selectOption([
  'red',
  'green'
]);

const options = await page.locator('#colors option:checked').allTextContents();

for (const option of options) {
    console.log(option);
}

//bootstarpdropdown
await page.locator('//input[@id="comboBox"][@type="text"]').click();
await page.waitForTimeout(5000); // Wait for 3 seconds
await page.locator('//div[text()="Item 3"]').click();


//alerts
page.once('dialog',async(dialog)=>{ 
await page.locator('//button[@onclick="myFunctionAlert()"][@id="alertBtn"]').click();
console.log(dialog.message());
await dialog.accept();

await page.locator('//button[@id="promptBtn"][@onclick="myFunctionPrompt()"]').click();
await dialog.accept('test automation');


});
});


















