package Utils;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.File;

public class ExcelUtils {
    public static String getTestData(int row, int col) {
        String data = "";
        try {
            
            String path = System.getProperty("user.dir") + File.separator + "test-data" + File.separator + "testingdata.xlsx";
            FileInputStream fis = new FileInputStream(path);
            Workbook wb = new XSSFWorkbook(fis);
            DataFormatter df = new DataFormatter();
            data = df.formatCellValue(wb.getSheetAt(0).getRow(row).getCell(col));
            wb.close();
        } catch (Exception e) {
            System.out.println("Excel Error: " + e.getMessage());
        }
        return data.trim(); // Important: removes any leading/trailing spaces
    }
}