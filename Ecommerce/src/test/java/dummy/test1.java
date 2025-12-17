package dummy;

import java.io.IOException;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import basesetup.BaseClass;

import main.Testlistner;
import main.retrivedata2;
import main.usedatadriven;
@Test(dataProvider ="logindata",dataProviderClass=usedatadriven.class)
@Listeners(Testlistner.class)
public class test1  {
public WebDriver driver;
@BeforeTest
@Parameters({"browser"})
public void setup(String br) {
	 switch (br.toLowerCase()) {
     case "chrome":
         driver = new ChromeDriver();
         break;
     case "firefox":
         driver = new FirefoxDriver();
         break;
     case "edge":
        driver = new EdgeDriver();
         break;
     default:
         System.out.println("Invalid browser name! Defaulting to Chrome.");
         return;//return entire method will be exit
        
 }
	
	 driver.manage().window().maximize();
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

}

@Test(dataProvider="logindata",dataProviderClass =retrivedata2.class)
public void setup(String Username,String password) {
//driver=new ChromeDriver();
driver=new EdgeDriver();
 driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
driver.findElement(By.name("username")).sendKeys(Username);
driver.findElement(By.name("password")).sendKeys(password);
driver.findElement(By.xpath("//button[@type=\"submit\"][text()=\" Login \"]"))
.click();
}	
}


