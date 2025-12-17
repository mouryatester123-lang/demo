package main;

import org.openqa.selenium.By;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import basesetup.BaseClass;

public class paratailldata extends BaseClass{
@BeforeTest
public  void setup() {
BaseClass.getDriver();
		
}

@Test(dataProvider="loginData")
public void logindata(String Username, String password) {
	driver.findElement(By.xpath("//input[@placeholder=\"Username\"][@name=\"username\"]")).sendKeys(Username);
	driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys(password);
	driver.findElement(By.xpath("//button[@type=\"submit\"][text()=\" Login \"]"))
	.click();
	}		
	
@DataProvider(indices = {0,1})	
public Object[][] logindata() {
	return  new Object[][]{
	{"Admin","admin123"},
	{"Admin","admin123"},
	{"Admin","admin"}
	
};
}
}
	


