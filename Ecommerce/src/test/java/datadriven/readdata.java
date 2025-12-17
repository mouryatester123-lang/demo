package datadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readdata {

	public static void main(String[] args) throws IOException {
String filepath=System.getProperty("user.dir")+"\\target\\dataretrive.xlsx";	
//reading data
FileInputStream fi=new FileInputStream(filepath);
XSSFWorkbook book=new XSSFWorkbook();
XSSFSheet sheet=book.getSheet("data");
int rows=sheet.getLastRowNum();
System.out.println(rows);
int cells=sheet.getRow(1).getLastCellNum();
System.out.println(cells);
for(int r=0;r<=rows;r++) {
	XSSFRow crow=sheet.getRow(r);
	for(int c=0;c<cells;c++) {
		XSSFCell celldata=crow.getCell(c);
	System.out.println(celldata.toString()+"\t");	
		}
	System.out.println();
}
book.close();
fi.close();



	}

}
