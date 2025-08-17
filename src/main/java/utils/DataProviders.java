package utils;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	//this method taking data from the excel and cinver it into the String array
	@DataProvider(name ="HotelBooking")
	public String[][] HotelData(){
		String path = "src/test/resources/HotelBookingdd.xlsx";
		ExcelUtils excel = new ExcelUtils(path);
		int RowNum = excel.getRowNum("Sheet1");
		int ColNum = excel.getcellNum("Sheet1");
		String [][]result = new String[RowNum][ColNum];
		for(int i = 1;i <= RowNum;i++) {
			for(int j = 0;j < ColNum;j++) {
				result[i-1][j] = excel.getCellValue("Sheet1", i, j);
			}
		}
		return result;
		
	}

}
