package basicSeleniumPractice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;




public class ReadDataFromExcel {

	public static void main(String[] args) throws IOException {
		
        FileInputStream fis = new FileInputStream(".\\Data\\countries.xlsx");
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFSheet sheet = wb.getSheet("Country");
        DataFormatter df = new DataFormatter();
        
        for(Row row : sheet) {

            for(Cell cell : row) {
                String value = df.formatCellValue(cell);
                System.out.print(value + " | ");
                
            }
    
            System.out.println();
        }
        
        wb.close();
        fis.close();
		
		
/*
		Iterator it= sheet.iterator();
		
		while(it.hasNext())
		{
			XSSFRow row =(XSSFRow) it.next();
			Iterator cellit=row.cellIterator();
			
			
			while(cellit.hasNext()) {
				XSSFCell cell =(XSSFCell) cellit.next();
				
				switch(cell.getCellType()) {
				case STRING: System.out.print(cell.getStringCellValue()); 
				break;
				case NUMERIC:System.out.print(cell.getNumericCellValue());
				break;
				case BOOLEAN:System.out.print(cell.getBooleanCellValue());
				break;								
				}	
				System.out.print(" | ");
			}
			System.out.println();			
		}
	
	*/	
	}
}
