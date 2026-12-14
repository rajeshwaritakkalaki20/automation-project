package com.demowebdshop.utilities;

import java.io.FileInputStream;
import java.io.IOException;


import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExeclUtility {
	public String readCellData(String sheetName,int rowNum,int cellNum) throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook(new FileInputStream(FrameworkConstants.excelFilePath));
		XSSFSheet sheet=workbook.getSheet(sheetName);
		String data=sheet.getRow(rowNum).getCell(cellNum).getStringCellValue();
		workbook.close();
		return data;
		
		public Object[][] getMultipleDataSets(String sheetName) throws FileNotFoundException{
			XSSFWorkbook workbook = new XSSFWorkbook(new FileInputStream(FrameworkConstants.excelFilePath));
			XSSFSheet sheet=workbook.getSheet(sheetName);
			int rowCount=sheet.getLastRowNum();
			int columnCount=sheet.getRow(0).getLastCellNum();
			Object[][] data =new Object[rowCount][columnCount];
			for (int i = 1; i <=rowCount;i++ ){
				(int j = 0; j <columnCount;j++ ) {
					data[i-1][j]=sheet.getRow(i).getCell(j).getStringCellValue();
				}
				workbook.close();
				
				
			}
			return data;
			
			
		}
		
	}

}
