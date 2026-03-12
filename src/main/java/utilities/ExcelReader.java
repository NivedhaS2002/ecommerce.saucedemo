package utilities;

import java.io.InputStream;

import org.apache.poi.xssf.usermodel.*;

public class ExcelReader {

	public static Object[][] getData() throws Exception {

	    InputStream file = ExcelReader.class.getClassLoader().getResourceAsStream("testdata.xlsx");

	    XSSFWorkbook workbook = new XSSFWorkbook(file);
	    XSSFSheet sheet = workbook.getSheet("Sheet1");

	    int rows = sheet.getLastRowNum();

	    Object[][] data = new Object[rows][2];

	    for (int i = 1; i <= rows; i++) {

	        XSSFRow row = sheet.getRow(i);

	        if (row != null) {

	            XSSFCell cell1 = row.getCell(0);
	            XSSFCell cell2 = row.getCell(1);

	            data[i-1][0] = (cell1 != null) ? cell1.getStringCellValue() : "";
	            data[i-1][1] = (cell2 != null) ? cell2.getStringCellValue() : "";
	        }
	    }

	    workbook.close();

	    return data;
	}

}