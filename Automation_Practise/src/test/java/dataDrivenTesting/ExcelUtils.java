package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	 public static Object[][] getExcelData(String filePath, String sheetName) throws IOException {

	        FileInputStream fis = new FileInputStream(filePath);
	        XSSFWorkbook wb = new XSSFWorkbook(fis);
	        XSSFSheet sheet = wb.getSheet(sheetName);

	        int rowCount = sheet.getLastRowNum();
	        int colCount = sheet.getRow(0).getLastCellNum();

	        Object[][] data = new Object[rowCount][colCount];

	        DataFormatter df = new DataFormatter();

	        for (int i = 1; i <= rowCount; i++) {
	            for (int j = 0; j < colCount; j++) {
	                data[i - 1][j] = df.formatCellValue(sheet.getRow(i).getCell(j));
	            }
	        }

	        wb.close();
	        fis.close();

	        return data;
	    }

}
