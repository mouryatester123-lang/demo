package dummy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test7 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
       driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
       Thread.sleep(5000);
driver.findElement(By.xpath("/html/body/div[2]/div/div/div[1]/button")).click();
       
       

	}

}
