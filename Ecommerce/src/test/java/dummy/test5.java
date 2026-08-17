package dummy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class test5 {
 static WebDriver driver;
 @BeforeTest
 @Parameters("browser")
public void setup(String browser) {
	 if(browser.equalsIgnoreCase("chrome"))
	 driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	}
	
 @Test
 @Parameters("url")
	public void launch(String url) {
	driver.get(url);	
	String expect=driver.findElement(By.xpath("//div[@name=\"Cross-Column\"]//div//ul//a[text()=\"Home\"]")).getText();
	String actul=driver.findElement(By.xpath("//div[@name=\"Cross-Column\"]//div//ul//a[text()=\"Home\"]")).getText();
	Assert.assertEquals(expect,actul);
	Assert.assertFalse(driver.findElement(By.xpath("//button[@name=\"star\"]")).isDisplayed());
	 
	   
	Assert.assertTrue(driver.findElement(By.xpath("//button[@name=\"start\"]")).isDisplayed());
	String title=driver.getTitle();
System.out.println(title);
String exp="Automation Testing Practice";
String act="Automation Testing Pactice";

	}
	@AfterTest
	public void teardown() {
		driver.close();
		
	}
	

}
