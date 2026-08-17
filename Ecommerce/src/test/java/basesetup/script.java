package basesetup;

import java.sql.Time;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

;

public class script {

	public static void main(String[] args) throws InterruptedException {
		
    WebDriver driver=new ChromeDriver(); 
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); // complete application wait few seconds
    driver.get("https://testautomationpractice.blogspot.com/ ");
    
    // all week days select single  time click ->1
    
       
       
       // all texts print console
       List<WebElement>daystext=driver.findElements(By.xpath("//label[@class=\"form-check-label\"]"));
       
       for(WebElement day:daystext) {  //advance for loop
    	  // day.click();
    	   Thread.sleep(3000);  //explicity wait
    	     String result =day.getText();
    	     System.out.println(result.toString());
       }
       
    // all week days select single  time click ->2
       
       List<WebElement> days=driver.findElements(By.xpath("//input[@class=\"form-check-input\"][@type=\"checkbox\"]"));
       
       for(WebElement  day:days) {
    	   day.click();
       }
       
       
       //drop down -->3 
       
      WebElement dropdown=driver.findElement(By.xpath("//select[@class=\"form-control\"][@id=\"country\"]"));
       
       Select sc=new Select(dropdown);
         sc.selectByVisibleText("Japan");
         
        // drop down -->4 print all countrys
         
         List<WebElement> items=driver.findElements(By.xpath("//Select[@id=\"country\"][@class=\"form-control\"]//option"));
         
         for( WebElement place:items) {
        	   Thread.sleep(3000);
        	   /* String places=place.getText();
        	    System.out.println(places);*/
        	 place.click();
         }
         		
    
    
    
    
    

	}

}
