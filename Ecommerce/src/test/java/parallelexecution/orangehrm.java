package parallelexecution;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import basesetup.BaseClass;
@Listeners(TestListener.class)
public class orangehrm extends BaseClass{
	
	public  WebDriver driver;
@BeforeClass
public void setup(){
	driver=new ChromeDriver();
	 driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
}
@Test
public void loginpage() throws IOException {
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	BaseClass.failedtakeScreenshot(driver,"testname");
	driver.findElement(By.xpath("//butt[@class=\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\"]"))
	.click();
}

@AfterTest
public  void closebrowser() {
	driver.close();
	
}
}
