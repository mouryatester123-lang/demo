package datadriven;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import retry.retry;

public class datadriven {

	static WebDriver driver;
	
@Test(dataProvider="dataproviding", retryAnalyzer =retry.class)
public void setup(String username,String password ) {
	
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.xpath("//input[@name=\"username\"][@placeholder=\"Username\"]")).sendKeys("Admin");
	driver.findElement(By.xpath("//input[@name=\"password\"][@placeholder=\"Password\"]")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type=\"submit\"][text()=\" Login \"]")).click();
	
	
}

@DataProvider()
public Object dataproviding() {
	return new  Object[][]{
	
{"Admin","admin123"},
{"Admin","admin12"},
{"Admin","admin123"}

};

	
}

	}


