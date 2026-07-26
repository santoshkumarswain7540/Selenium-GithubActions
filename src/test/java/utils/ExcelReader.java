package utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
		public static XSSFWorkbook xsf;
	    public static XSSFSheet xs;
	    
	    public static String ReadData(String path, String sheetname, int rows, int cols) throws Exception{
				xsf = new XSSFWorkbook(path);
		        xs = xsf.getSheet(sheetname); 
	         return new DataFormatter().formatCellValue(xs.getRow(rows).getCell(cols));
	    }
}
