const{test,expect} =require('@playwright/test');  // 3 types of vaibles java script 1.let 2.var 3.const
//define test cases -> 1

test("register", async({page})=>{    //-> test cases define ,make promise ,fixtion

//now genrated all methods  through fixtion (page)
//await means holding specifc time like thread sleep


await page.goto('https://demo.automationtesting.in/Register.html');

//text box
await page.locator("//input[@placeholder='First Name'][@ng-model='FirstName']").fill("play");
await page.locator("//input[@placeholder='Last Name'][@ng-model='LastName']").fill('java');
await page.locator("//textarea[@ng-model='Adress'][@rows='3'] ").fill('hyd');

//check box
await page.locator("//input[@value='Male'][@name='radiooptions']").check(); 
await page.locator("//input[@value='Cricket'][@id='checkbox1']").check();

//drop down
await page.locator("#Skills").selectOption('c');
await page.locator("#Skills").selectOption('c++');

await page.selectOption('#Skills','APIs');

await page.locator('//select[@id="yearbox"][@placeholder="Year"]').selectOption('2006');
//directly pass locator and element same time
await page.selectOption('//select[@placeholder="Month"][@ng-model="monthbox"]','June');

});