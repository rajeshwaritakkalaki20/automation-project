package com.practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcelFile2 {

	public static void main(String[] args) throws IOException {
		FileInputStream fis =new FileInputStream("./src/test/resources/test_specific_data/User Resistration.xlsx");
		//create the object of xssfWorkbook
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		//Navigate to sheet
		XSSFSheet sheet= workbook.getSheet("Sheet1");		
		//NAVIGATE TO A Row
		XSSFRow row= sheet.getRow(2);
		
		//NAVIGATE TO A CELL
				XSSFCell cell= row.getCell(2);
				//Converting the cell value into string
				String cellValue=cell.getStringCellValue();
				//Print the value
				
				System.out.println(cellValue);
				workbook.close();
				fis.close();

	}

}
