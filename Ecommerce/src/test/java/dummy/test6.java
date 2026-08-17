package dummy;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class test6 {
	
	public WebDriver driver;
	@BeforeTest (groups= {"smoke"})
	public void setup() {
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			                                                                                                                                    
		}
	@Test(groups = {"smoke"} )
	public void login()  {
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys("jackson");
		driver.findElement(By.xpath("//input[@value=\"Male\"][@type=\"radio\"]")).click();
		
		
	}
	@Test
	public void hobbies() throws InterruptedException {
	List<WebElement>hobbies=driver.findElements(By.xpath("//input[@type=\"checkbox\"]"));
	for(WebElement hob:hobbies) {
		hob.click();
		Thread.sleep(3000);
	}
	
	WebElement dropdown=driver.findElement(By.cssSelector("#Skills"));
	Select sc=new Select(dropdown);
	sc.selectByVisibleText("C++");
			
	
}

}

