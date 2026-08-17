package datadriven;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class stdata {

	public static void main(String[] args) throws IOException {
		String file=".\\Testdata\\web.xlsx";

FileOutputStream fi=new FileOutputStream(file);
XSSFWorkbook book=new XSSFWorkbook();
       XSSFSheet sheet=book.createSheet("abc");
       Scanner sc=new Scanner(System.in);
       System.out.println("how many rows want");
      int rows=sc.nextInt();
      System.out.println("how many cells want");
      int cells=sc.nextInt();
       sc.nextLine();
      for(int r=0;r<rows;r++) {
    	    XSSFRow row=sheet.createRow(r);
    	    for(int c=0;c<cells;c++) {
    	    String data=sc.nextLine();
    	   XSSFCell cell=row.createCell(c);
    	   cell.setCellValue(data);
    	   }
    	  
      }
      book.write(fi);

	}

}
