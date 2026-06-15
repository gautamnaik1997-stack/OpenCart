package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "LoginData")
	public String[][] getData() throws IOException {
		String path = ".\\testData\\OpenCart_LoginData.xlsx";
		
		ExcelUtility xlutils = new ExcelUtility(path);
		int totalrows = xlutils.rowCount("Sheet1");
		int totalcells = xlutils.cellCount("Sheet1", 1);
		
		String loginData[][] = new String[totalrows][totalcells];
		
		for(int r=1; r<=totalrows; r++) {
			for (int c=0; c<totalcells; c++) {
				loginData[r-1][c] = xlutils.getSpecificCellData("Sheet1", r, c);
			}
		}
		return loginData;
	}
}
