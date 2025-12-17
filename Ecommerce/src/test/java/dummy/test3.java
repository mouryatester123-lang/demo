package dummy;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test3 {
	public WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		 driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	   
	}
	@Test
	public void launch() {
	driver.get("https://demo.automationtesting.in/Register.html");	
	Assert.assertTrue(false);
	}

	}

