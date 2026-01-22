package basicSeleniumPractice;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

public class WriteExcel {

    public static void main(String[] args) throws Exception {

        // Create Workbook & Sheet
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet =  workbook.createSheet("CountryData");

        // Data to write
        Object[][] data = {
                {"Country", "Capital", "Population"},
                {"India", "Delhi", 500000},
                {"France", "Paris", 800000},
                {"Germany", "Berlin", 3200000},
                {"England", "London", 2300000},
                {"Belarus", "Minsk", 7400000},
                {"Belgium", "Brussels", 2200000},
                {"Denmark", "Copenhagen", 430000},
                {"Ireland", "Dublin", 630000},
                {"Israel", "Jerusalem", 6900000},
                {"Italy", "Rome", 5400000},
                {"Romania", "Bucharest", 1200000},
                {"Russia", "Moscow", 6400000}
        };

        int rowCount = 0;

        for (Object[] rowData : data) {
            Row row =  sheet.createRow(rowCount++);
            int colCount = 0;

            for (Object field : rowData) {
                Cell cell = row.createCell(colCount++);

                if (field instanceof String)
                    cell.setCellValue((String) field);
                else if (field instanceof Integer)
                    cell.setCellValue((Integer) field);
            }
        }

        // Write to file
        FileOutputStream fos = new FileOutputStream(".\\Data\\CountryData.xlsx");
        workbook.write(fos);

        fos.close();
        workbook.close();

        System.out.println("Excel file written successfully!");
    }
}
