package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class dummy {
	// chrome browser cominucte
	//screen full size
	//google search bar url enter any
	// taken sum time 
	//open url

	
	// locators
//	1) xpath  2) id 3) class 4)cssSelector  5)partailllinktext 6)classname 7)name
	
	
	
	public  static void main(String[] args) { //
		WebDriver  driver =new ChromeDriver(); //chrome 
		
		//seelnium script commu  chrome browser  //https 
		driver.manage().window().maximize(); //full size screen
		
	driver.get("https://testautomationpractice.blogspot.com/");  
	// geting url in browser
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //application  load//implicty wait
	driver.findElement(By.xpath("//input[@id=\"name\"][@placeholder=\"Enter Name\"]")).sendKeys("java");
	driver.findElement(By.xpath("//input[@placeholder=\"Enter EMail\"]")).sendKeys("selenium@123");
	
	driver.findElement(By.xpath("//input[@value=\"male\"]")).click();
	
	
	
		
		
		
		
		
		

	}

}
