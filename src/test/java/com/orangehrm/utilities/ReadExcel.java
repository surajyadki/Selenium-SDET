package com.orangehrm.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import com.orangehrm.genericscripts.I_ApplicationConstants;

public class ReadExcel implements I_ApplicationConstants{
	@DataProvider(name = "UserData")
	public String[][] ReadExcelData() throws IOException {
		FileInputStream fis = new FileInputStream(excelPath);
		XSSFWorkbook book = new XSSFWorkbook(fis);
		String Sheet=ReadPropertyFile.readData("sheetName");
		XSSFSheet sheet = book.getSheet(Sheet);
		int lastrow = sheet.getLastRowNum();
		String[][] data = new String[lastrow][sheet.getRow(0).getLastCellNum()];
		for (int r = 1; r <= lastrow; r++) {
			XSSFRow row = sheet.getRow(r);
			for (int c = 0; c < row.getLastCellNum(); c++) {
				XSSFCell cell = row.getCell(c);
				String val = cell.getStringCellValue();
				data[r - 1][c] = val;
			}
		}
		book.close();
		fis.close();
		return data;

	}
}
