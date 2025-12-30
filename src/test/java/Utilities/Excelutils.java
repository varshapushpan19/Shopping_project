package Utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutils {

	

	 public static int getRowCount(String xl, String sheet) {

	        try {
	            FileInputStream fs = new FileInputStream(xl);
	            XSSFWorkbook wb = new XSSFWorkbook(fs);
	            XSSFSheet sh = wb.getSheet(sheet);

	            int rowCount = sh.getLastRowNum();

	            wb.close();
	            fs.close();

	            return rowCount;

	        } catch (Exception e) {
	            return 0;
	        }
	    }

	    public static String getCellValueString(String xl, String sheet, int r, int c) {

	        try {
	            FileInputStream fs = new FileInputStream(xl);
	            XSSFWorkbook wb = new XSSFWorkbook(fs);
	            XSSFSheet sh = wb.getSheet(sheet);
	            XSSFCell cell = sh.getRow(r).getCell(c);

	            String value = "";

	            if (cell.getCellType() == CellType.STRING) {
	                value = cell.getStringCellValue();
	            } else {
	                value = cell.getRawValue();
	            }

	            wb.close();
	            fs.close();

	            return value;

	        } catch (Exception e) {
	            return "";
	        }
	    }
	}