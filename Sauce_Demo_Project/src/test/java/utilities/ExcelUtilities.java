package utilities;

import java.io.*;

import jxl.Sheet;
import jxl.Workbook;

public class ExcelUtilities {
    Workbook workbook;
    Sheet sheet;

    public ExcelUtilities(String path, String sheetName) throws Exception {
        FileInputStream fis = new FileInputStream(path);
        workbook = Workbook.getWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
    }

    public String getCellData(int row, int col) {
        return sheet.getCell(col, row).getContents();
    }
}