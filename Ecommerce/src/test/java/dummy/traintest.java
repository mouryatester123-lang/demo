package dummy;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basesetup.BaseClass;

public class traintest {
public static WebDriver driver;
	@BeforeTest
	public void  launchapplication() {
	 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://erail.in/#google_vignette");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
}
	
	@Test
	public void selecttextdropdown() {
		WebElement cleartext=driver.findElement(By.xpath("//input[@id=\"txtStationFrom\"]"));
		cleartext.clear();
	cleartext.sendKeys("DEL");
	
	WebElement location=driver.findElement(By.xpath("//div[@title=\"Delhi Azadpur\"]"));
	System.out.println(location.getText());
		
	
	}
	@Test
	
 public void createExpectedStationExcel(String filePath) throws Exception {
	        XSSFWorkbook workbook = new XSSFWorkbook();
	        XSSFSheet sheet = workbook.createSheet("ExpectedStations");

	        List<String> expectedStations = Arrays.asList(
	                "Denduluru",
	                "Delang",
	                "Delhi",
	                "Delhi Azadpur",
	                "Delhi Cantt"
	        );

	        for (int i = 0; i < expectedStations.size(); i++) {
	            sheet.createRow(i).createCell(0)
	                 .setCellValue(expectedStations.get(i));
	        }

	        FileOutputStream fos = new FileOutputStream(filePath);
	        workbook.write(fos);
	        workbook.close();
	        fos.close();
	    }
	
	@Test
	 public static List<String> getStationList(WebElement dropdown){
		Select select = new Select(dropdown);
        List<String> stations = new ArrayList<>();

        for (WebElement option : select.getOptions()) {
            stations.add(option.getText().trim());
        }
		return stations;
		
	}
	public static void writeActualStations(String filePath, List<String> stations)
            throws Exception {

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("ActualStations");

        for (int i = 0; i < stations.size(); i++) {
            sheet.createRow(i).createCell(0)
                 .setCellValue(stations.get(i));
        }

        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);
        workbook.close();
        fos.close();
    }


@Test
public static List<String> readExpectedStations(String filePath)
        throws Exception {

    List<String> stations = new ArrayList<>();
    FileInputStream fis = new FileInputStream(filePath);
    XSSFWorkbook workbook = new XSSFWorkbook(fis);
    XSSFSheet sheet = workbook.getSheet("ExpectedStations");

    for (int i = 0; i <= sheet.getLastRowNum(); i++) {
        stations.add(sheet.getRow(i).getCell(0)
                          .getStringCellValue());
    }

    workbook.close();
    fis.close();
    return stations;
}


}

	