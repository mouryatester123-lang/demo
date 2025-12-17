package main;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class usedatadriven {
@DataProvider(name="logindata")
	public static String[][] main() throws IOException {
		
String filepath=System.getProperty("user.dir")+"\\target\\dataretrive.xlsx";
//readingmode
FileInputStream file=new FileInputStream(filepath);
XSSFWorkbook book=new XSSFWorkbook(file);
XSSFSheet sheet=book.getSheet("data");
int rows=sheet.getLastRowNum();
System.out.println(rows);
int cells=sheet.getRow(0).getLastCellNum();
System.out.println(cells);
String[][]data=new String[rows][cells];

for(int r=1;r<=rows;r++) {
	XSSFRow crow =sheet.getRow(r);
	for(int c=0;c<cells;c++) {
		XSSFCell celldata=crow.getCell(c);
		System.out.print(celldata.toString()+"\t");
	
	}
	System.out.println();
}
book.close();
file.close();

return data;


	}
}
