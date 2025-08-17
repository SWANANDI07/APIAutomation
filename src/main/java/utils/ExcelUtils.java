package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	String path;
	FileInputStream file;
	XSSFWorkbook wbook;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	
	public ExcelUtils(String path) {
		this.path = path;
	}
	
	//to get the count of row in excel
	public int getRowNum (String SheetName) {
		try {
			file = new FileInputStream(path);
			wbook = new XSSFWorkbook(file);
			sheet = wbook.getSheet(SheetName);
			int rownum = sheet.getLastRowNum();
			file.close();
			wbook.close();
			return rownum;
		}catch(Exception e) {
			System.out.println("Error in getrownum -"+e.getMessage());
			return -1;
		}
	}
	//to get the count of cell in a row
	public int getcellNum(String sheetName) {
		try {
			file = new FileInputStream(path);
			wbook = new XSSFWorkbook(file);
			sheet = wbook.getSheet(sheetName);
			row = sheet.getRow(0);
			int cellCount = row.getLastCellNum();
			return cellCount;
		}catch(Exception e) {
			System.out.println("Error in getcolumnnum -"+e.getMessage());
			return -1;
		}
		
	}
	//to get actual value of the cell
	public String getCellValue(String sheetName,int rowNum,int colNum) {
		
		try {
			file = new FileInputStream(path);
			wbook = new XSSFWorkbook(file);
			sheet = wbook.getSheet(sheetName);
			row = sheet.getRow(rowNum);
			cell = row.getCell(colNum);
			DataFormatter d = new DataFormatter();
			String data = d.formatCellValue(cell);
			return data;
		}catch(Exception e) {
			System.out.println("Error in getcellvalue -"+e.getMessage());
			return "";
		}
		
	}
	
}
