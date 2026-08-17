package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class demosite {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		//driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");
driver.findElement(By.xpath(" //input[@id=\"name\"][@placeholder=\"Enter Name\"]")).sendKeys("abiogos");
driver.findElement(By.xpath("//input[@id=\"email\"][@placeholder=\"Enter EMail\"]")).sendKeys("abiogos@123");
driver.findElement(By.xpath("//input[@id=\"phone\"][@placeholder=\"Enter Phon\"]")).sendKeys("728690835");

driver.findElement(By.xpath("//input[@id=\"mal\"]")).click();

		
		


	}

}
