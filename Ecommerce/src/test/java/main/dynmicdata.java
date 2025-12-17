package main;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class dynmicdata {

public static void main(String[] args) throws IOException {
			FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\Testdata\\file.xlsx");

			XSSFWorkbook book=new XSSFWorkbook();
			XSSFSheet sheet=book.createSheet("tester");
			Scanner sc=new Scanner(System.in);
			System.out.println("enter how many rows we want");
			int rows=sc.nextInt();
			
			System.out.println("enter how many cells we want");
			int cells=sc.nextInt();
			
			for(int r=0;r<=rows;r++) {
				XSSFRow crow=sheet.createRow(r);
				for(int c=0;c<cells;c++) {
					XSSFCell cell=crow.createCell(c);
					cell.setCellValue(sc.next());
					
				}
			}
book.write(file);
book.close();
	}

}

