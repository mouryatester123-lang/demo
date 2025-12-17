package main;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Writingmode {
//exfile-->workbook--->sheets--->Rows--->cells
	//writingmode
	//static
	public static void main(String[] args) throws IOException {
FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\Testdata\\myfile.xlsx");

XSSFWorkbook book=new XSSFWorkbook();
XSSFSheet sheet=book.createSheet("mourya");
XSSFRow row1=sheet.createRow(0);
row1.createCell(0).setCellValue("tester");
row1.createCell(1).setCellValue("developer");
row1.createCell(2).setCellValue("Api");

XSSFRow row2=sheet.createRow(1);
row2.createCell(0).setCellValue("12000");
row2.createCell(1).setCellValue("13000");
row2.createCell(2).setCellValue("14000");

XSSFRow row3=sheet.createRow(2);
row3.createCell(0).setCellValue("offer");
row3.createCell(1).setCellValue("joined");
row3.createCell(2).setCellValue("releving");

book.write(file);

file.close();
System.out.println("file is created");


	}

}
