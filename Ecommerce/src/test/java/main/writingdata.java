package main;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writingdata {

	public static void main(String[] args) throws IOException {
//writing mode
FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\Testdata\\automation.xlsx");
XSSFWorkbook book=new XSSFWorkbook();
XSSFSheet sheet=book.createSheet("chowdary");
XSSFRow row1=sheet.createRow(0);
row1.createCell(0).setCellValue("domain");
row1.createCell(1).setCellValue("salary");
row1.createCell(2).setCellValue("hike");
row1.createCell(3).setCellValue("experience");

XSSFRow row2=sheet.createRow(1);
row2.createCell(0).setCellValue("Tester");
row2.createCell(1).setCellValue("6Lpa");
row2.createCell(2).setCellValue("11Lpa");
row2.createCell(3).setCellValue("5.9years");

book.write(file);
file.close();
System.out.println("file is created");

	}

}
