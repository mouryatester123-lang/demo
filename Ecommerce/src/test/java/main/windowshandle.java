package main;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Listeners;
public class windowshandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//button[@onclick=\"return popup()\"][@id=\"PopUp\"]")).click();
		
	String mainwindow=driver.getWindowHandle();
	System.out.println(mainwindow);
	
	Set<String>windows=driver.getWindowHandles();
	
	for(String window:windows) {
		
		if(!window.equals(mainwindow)) {
			driver.switchTo().window(window);
			driver.manage().window().maximize();
			String tititle=driver.getTitle();
			System.out.println(driver.getTitle());
			if(tititle.equals("Fast and reliable end-to-end testing for modern web apps | Playwright")) {
				driver.manage().window().maximize();
				Actions ac=new Actions(driver);
				ac.sendKeys(Keys.END).build().perform();
				Thread.sleep(3000);
				//driver.findElement(By.xpath("//a[@class=\"footer__link-item\"][@href=\"/docs/intro\"]")).click();
				driver.close();
				//driver.switchTo().window("selenium");
				if(tititle.equals("selenium")) {
					driver.manage().window().maximize();
					//do actions
					driver.close();
				}
				driver.switchTo().window(mainwindow);
				//doactions
				Thread.sleep(3000);
				driver.findElement(By.xpath("//*[@id=\"input1\"]")).sendKeys("selenium");
				//shado dom
				driver.findElement(By.xpath("//*[@id=\"shadow_host\"]//input[1]")).sendKeys("java");
				driver.findElement(By.xpath("//*[@id=\"PageList1\"]/div/ul/li[1]/a")).click();
				
	}
			
		}
	}
	
	
	}

}
