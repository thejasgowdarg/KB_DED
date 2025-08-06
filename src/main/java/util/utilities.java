package util;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import base.Base;

public class utilities extends Base{
	
	public Workbook book;
    public Sheet sheet;
    public static String path="C:\\Users\\Tulasikumar\\eclipse-workspace\\KB_DED\\src\\main\\java\\testdata\\data.xlsx";

    public utilities() {
        try {
            FileInputStream file = new FileInputStream(path);
            book = new XSSFWorkbook(file);
            sheet = book.getSheet("Sheet");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getCellData(int rowNum, int colNum) {
        return sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
    }

    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    public void close() {
        try {
            book.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


