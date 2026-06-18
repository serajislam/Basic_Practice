package basicSeleniumPracticeForInterview;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcelInterview {

	public static void main(String[] args) throws IOException {
		
		readExcell(".\\Data\\countries.xlsx", "Country");
		
		
		
	}
	
	public static void readExcell(String filePath,String sheetName) throws IOException {
		
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheet(sheetName);
		
		if(sheet== null ) {
			System.out.println("sheet does not exist");
			return;
		}
		
		DataFormatter df = new DataFormatter();
		
		for(Row row:sheet) {
			for(Cell cell: row) {
				String data = df.formatCellValue(cell);
				System.out.print(data + " | ");
			}
			System.out.println();
		}
		
		
		fis.close();
		wb.close();
		
		
	}

	
}
