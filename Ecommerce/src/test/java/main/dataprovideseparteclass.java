package main;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import basesetup.BaseClass;

public class dataprovideseparteclass extends BaseClass{
	public WebDriver driver;
@Parameters({"browser"})
@BeforeTest
	public void setup(String browser) {
	//BaseClass.getDriver("chrome");

	}

@Test(dataProvider="logindata",dataProviderClass=datapassing.class)
public void login(String Username,String password) {
	driver.findElement(By.name("username")).sendKeys(Username);
	driver.findElement(By.name("password")).sendKeys(password);
	driver.findElement(By.xpath("//button[@type=\"submit\"][text()=\" Login \"]"))
	.click();	
}

}
