package datadriven;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class dynmic {

	public static void main(String[] args) throws IOException {
		String input =".//testdata//chowdary.xlsx";
		FileInputStream in=new FileInputStream(input);
		XSSFWorkbook book=new XSSFWorkbook();
		    XSSFSheet sheet=book.createSheet();
		Scanner sc=new Scanner(System.in);
		System.out.println("how many rows we want");
		  int rows=sc.nextInt();
		   System.out.println("how many cells we want");
		   int cells=sc.nextInt();
		   
		      sc.nextLine();
		   for(int i=0;i<rows;i++) {
			         
			   
			   
			   for(int j=0;j<cells;j++) {
				   
			   }
		   }
		   
		   
		   
		
		        

	}

}
