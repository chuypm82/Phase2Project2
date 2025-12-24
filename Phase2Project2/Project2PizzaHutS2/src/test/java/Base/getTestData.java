package Base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class getTestData {

	public static String getTestValue(String strKey) throws IOException {

		String filepath = "C://Users//chuyp//OneDrive//Escritorio//TestData//TestData1.xlsx";
		File f = new File(filepath);
		FileInputStream fis = new FileInputStream(f);

		Workbook wb = new XSSFWorkbook(fis);
		Sheet sh = wb.getSheet("Data");
		int rowNum = sh.getPhysicalNumberOfRows();

		for (int i = 1; i < rowNum; i++) {
			Row r = sh.getRow(i);
			String key = r.getCell(0).getStringCellValue();
			String value = r.getCell(1).getStringCellValue();
			if (key.equals(strKey)) {
				return value;
			}
				
		}
		return "";
	}
}
