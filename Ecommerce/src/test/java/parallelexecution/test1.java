package parallelexecution;


import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import basesetup.BaseClass;
@Listeners(TestListener.class)
public class test1 extends BaseClass {
	public WebDriver driver;
	@BeforeTest
public void setup() {
	 driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://testautomationpractice.blogspot.com/");
	
}
@Test()
public void footerlinks() throws InterruptedException {
	Actions ac=new Actions(driver);
	ac.sendKeys(Keys.END).build().perform();
	driver.findElement(By.xpath("//a[@href=\"https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html\"]")).click();
	driver.navigate().back();
	}

@Test
public void tabsbutton() throws IOException {
	BaseClass.failedtakeScreenshot(driver,"testname");
	driver.findElement(By.xpath("//input[@id=\"Wikipedia1_wikipedia-search-inp\"][@class=\"wikipedia-search-input\"]"))
	.sendKeys("selenium");
	driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
	
	
}
@AfterTest
public void tearDown() {
    if (driver!= null) {
        driver.quit();  // Clean up after each test
    }
}
}



