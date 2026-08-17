package basesetup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebook {

	public static void main(String[] args) {
		
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		  driver.get("https://www.facebook.com/reg/?entry_point=login&next=");
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  //first name
		  driver.findElement(By.xpath("//input[@id=\"_R_1cl2p4jikacppb6amH1_\"]")).sendKeys("selenium");
		  
		  driver.findElement(By.xpath("/Input[@id=\"_R_6ad8p4jikacppb6amH1_\"]")).sendKeys("45678");
	}

}
