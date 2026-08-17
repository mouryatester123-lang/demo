package paralleldata;
//here data provider staticlly
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basesetup.BaseClass;
import main.retrivedata2;

public class test1 {
	public WebDriver driver;
	//here provide dataprovider class name and method name are data provider name
@Test(dataProvider="log")     
	public void setup(String Username,String password) {
	driver=new ChromeDriver();
	 driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    driver.findElement(By.name("username")).sendKeys(Username);
	driver.findElement(By.name("password")).sendKeys(password);
	driver.findElement(By.xpath("//button[@type=\"submit\"][text()=\" Login \"]"))
	.click();
	}
@DataProvider(name="log",parallel=true)       
public Object[][] logindata(){              
	 return new Object[][] { 
         { "Admin", "admin123" },
         { "Admin", "admin123" },
         { "Admin", "admin12" }
         
     };

}
}

