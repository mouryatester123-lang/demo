package basesetup;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class test5 {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		  driver.get("https://practice.expandtesting.com/dynamic-table");
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
List<WebElement>rows=driver.findElements(By.xpath("//table[@class=\"table table-striped\"]//tbody//tr"));

System.out.println(rows.size());

for(int r=1;r<=rows.size();r++) {
	
	WebElement name=driver.findElement(By.xpath("//table[@class=\"table table-striped\"]//tbody//tr["+r+"]//td[1]"));
	System.out.println(name.getText());
	
	
}

	}

}
