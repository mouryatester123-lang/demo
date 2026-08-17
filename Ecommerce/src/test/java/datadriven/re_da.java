package datadriven;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import retry.retry;

public class re_da {

	// TODO Auto-generated constructor stub

@Test (retryAnalyzer =retry.class)	
public void table() throws FileNotFoundException  {

String input=".\\Testdata\\table.xlsx ";
FileInputStream in=new FileInputStream(input);
XSSFWorkbook book=new XSSFWorkbook();
XSSFSheet sheet=book.getSheet("data");
int row=sheet.getLastRowNum();
System.out.println(row);
int cells=sheet.getRow(1).getLastCellNum();

for(int r=0;r<=row;r++) {
     XSSFRow crow=sheet.getRow(r);
	
	for(int c=0;c<cells;c++) {
		XSSFCell celldata=crow.getCell(c);
	System.out.println(celldata.toString()+"\t");	
	
	
			
}
	
}

 















}


}
