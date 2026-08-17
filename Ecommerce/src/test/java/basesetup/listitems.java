package basesetup;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class listitems {

	public static void main(String[] args) {
			
	//driver intialle
	WebDriver driver=new ChromeDriver(); //chrome browser//chrome
	driver.manage().window().maximize(); //full screen
	driver.get("https://testautomationpractice.blogspot.com/");//launch url
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));// hole webelemts can wiat specific time 15
	
	//select all items in table and rows
	
  List <WebElement> rows=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tbody//tr")); //7rows hold one varible retrun type
   //web element store list
  System.out.println(rows.size());
//web element store list
  List <WebElement> info=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tbody//tr//td")); 
  
 for(WebElement list:info) { //7 rows looping //7 times looping
	       System.out.println(list.getText());
	 
 }
	
	
	driver.close();

	
	}

}


