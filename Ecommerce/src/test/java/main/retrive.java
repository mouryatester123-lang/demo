package main;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class retrive {
 
public static void main(String[] args) throws Throwable {
				String filePath = System.getProperty("user.dir") + "\\target\\Book1.xlsx";
				//reading mode
				FileInputStream file=new FileInputStream(filePath);
				XSSFWorkbook book=new XSSFWorkbook(file);
				XSSFSheet sheet=book.getSheet("data");//1 xl sheet
				int rows=sheet.getLastRowNum();
				System.out.println(rows);
				int cells=sheet.getRow(1).getLastCellNum();
				System.out.println(cells); 
				 
				for(int r=0;r<=rows;r++) {
				XSSFRow	crow =sheet.getRow(r);//extracting row   {here first read row and get all cells}
					for(int c=0;c<cells;c++) {
						XSSFCell celldata=crow.getCell(c);//extracting cells//0
						System.out.print(celldata.toString()+"\t");//mourya
					}
					System.out.println();
				}
				book.close();
				file.close();
				
				
				
				
				
				
				
			}

		

	}


