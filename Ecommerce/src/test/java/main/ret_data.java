package main;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ret_data {

	public static void main(String[] args) throws IOException {
		
String filepath=System.getProperty("user,dir")+"\\target\\Book2.xlsx";
FileInputStream file=new FileInputStream(filepath);
XSSFWorkbook book=new XSSFWorkbook(file);


		
	}

}
