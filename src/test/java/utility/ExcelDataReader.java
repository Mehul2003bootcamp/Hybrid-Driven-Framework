package utility;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataReader {
	XSSFWorkbook wb;
    // Constructor – loads Excel file
    public ExcelDataReader() {
        File src = new File("D:\\selenium Programmes\\HybridDrivenFrameworkUsingPageObjectModel\\TestData\\Book 5.xlsx");
        try {
            FileInputStream fis = new FileInputStream(src);
            wb = new XSSFWorkbook(fis);
        } catch (Exception e) {
            System.out.println("Unable to load Xls file " + e.getMessage());
        }
    }
    // Get String data using sheet index
    public String getStringData(int sheetIndex, int row, int column) {
        return wb.getSheetAt(sheetIndex)
                 .getRow(row)
                 .getCell(column)
                 .getStringCellValue();
    }
    // Get String data using sheet name
    public String getStringData(String sheetName, int row, int column) {
        return wb.getSheet(sheetName)
                 .getRow(row)
                 .getCell(column)
                 .getStringCellValue();
    }
    // Get Numeric data
    public double getNumericData(String sheetName, int row, int column) {
        return wb.getSheet(sheetName)
                 .getRow(row)
                 .getCell(column)
                 .getNumericCellValue();
    }
}