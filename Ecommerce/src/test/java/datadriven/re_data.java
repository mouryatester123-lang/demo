package datadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class re_data {

public static void main(String[] args) throws IOException {

String filepath=System.getProperty("user.dir")+"\\target\\table.xlsx";

FileInputStream in=new FileInputStream(filepath);
XSSFWorkbook book=new XSSFWorkbook(in);
XSSFSheet sheet=book.getSheet("data");
int row=sheet.getLastRowNum();
System.out.println(row);
int cell=sheet.getRow(1).getLastCellNum();
System.out.println(cell);

for(int r=0;r<=row;r++) {
	XSSFRow crow=sheet.getRow(r);
	
	for(int c=0;c<cell;c++) {
		   XSSFCell celldata=crow.getCell(c);
		   System.out.println(celldata.toString()+"\t");
		
	}
	System.out.println();
	book.close();
	in.close();
}



	
	
		

	}

}
