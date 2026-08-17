package basesetup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class abcd {

	public static void main(String[] args) {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://testautomationpractice.blogspot.com/");
	
	driver.findElement(By.xpath("//input[@value=\"sunday\"][@id=\"sunday\"]")).click();
	driver.findElement(By.xpath("//input[@id=\"tuesday\"][@value=\"tuesday\"]")).click();

	
	
	}

}
