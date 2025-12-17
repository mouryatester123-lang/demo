package main;

import java.io.FileInputStream;
import java.util.Arrays;

import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class retrivedata2 {
	@DataProvider(name="logindata")
	public static String[][] main( ) throws Throwable {
	String filePath = System.getProperty("user.dir") + "\\target\\dataretrive.xlsx";
	//reading mode
	FileInputStream file=new FileInputStream(filePath);
	XSSFWorkbook book=new XSSFWorkbook(file);
	XSSFSheet sheet=book.getSheet("data");
	int rows=sheet.getLastRowNum();
	System.out.println(rows);
	int cells=sheet.getRow(0).getLastCellNum();
	System.out.println(cells);
	//create two dimeasional array here
	String[][]data=new String[rows+1][cells];
	
	for(int r=0;r<=rows;r++) {
	//XSSFRow	crow =sheet.getRow(r);//extracting row   {here first read row and get all cells}
		for(int c=0;c<cells;c++) {
			/*XSSFCell celldata=crow.getCell(c);//extracting cells
			System.out.print(celldata.toString()+"\t");*/
			DataFormatter df=new DataFormatter();
		data[r][c]=df.formatCellValue(sheet.getRow(r).getCell(c));
			
		}
		//System.out.println();
	}
	book.close();
	file.close();
	
	/*for(String[] dataarr:data) {
		System.out.println(Arrays.toString(dataarr));
	}*/
	return data;
}



}

	
	
	
	

