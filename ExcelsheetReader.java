package com.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelsheetReader {
	public static String getData(int row, int cell) throws IOException
	{
		String data="";
		
		FileInputStream fis = new FileInputStream("src/test/resources/Login page Data.xlsx/");
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		DataFormatter dd = new DataFormatter();
		XSSFSheet sh = workbook.getSheet("Sheet1");
		data= dd.formatCellValue(sh.getRow(row).getCell(cell));
		return data;
		
	}

}
