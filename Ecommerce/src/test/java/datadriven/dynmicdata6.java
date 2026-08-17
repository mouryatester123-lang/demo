package datadriven;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class dynmicdata6 {

    		public static void main(String[] args) throws Exception  {
    			String filepath=".\\Testdata\\mourya.xlsx";
    		FileOutputStream fo=new FileOutputStream(filepath);
    		XSSFWorkbook book=new XSSFWorkbook();
    		XSSFSheet sheet=book.createSheet("abc");
    		Scanner sc=new Scanner(System.in);
    		System.out.println("how many rows we want");
    		   int rows=sc.nextInt();
    		  System.out.println("how many cells we want"); 
    		  int cells=sc.nextInt();
    		  
    		  sc.nextLine();
    		  for(int r=0;r<rows;r++) {
    			    XSSFRow row=sheet.createRow(r);
    			  
    			  for(int c=0;c<cells;c++) {
    				 
    			    String data = sc.nextLine();
    				  XSSFCell cell=row.createCell(c);
    				  cell.setCellValue(data);
    				  
    			  }
    		  }
    		  book.write(fo);
    		  System.out.println("Excel file written successfully to: " + filepath);
    		

    		}

    	}


