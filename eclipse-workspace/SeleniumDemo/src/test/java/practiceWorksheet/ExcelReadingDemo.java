package practiceWorksheet;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReadingDemo {

	public static void main(String[] args) throws IOException {

		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/TestData/Data.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int total_rows = sheet.getLastRowNum();
		int total_columns = sheet.getRow(0).getLastCellNum();

		System.out.println("Total no of rows :" + total_rows);// 4
		System.out.println("Total no of columns :" + total_columns);// 4

		for (int r =0; r <= total_rows; r++)
		{
			XSSFRow currentRow = sheet.getRow(r);

			for (int c =0; c < total_columns; c++)
			{
				XSSFCell cell = currentRow.getCell(c);
				System.out.print(cell.toString() + "\t");
			}
			System.out.println();

		}workbook.close();
		fis.close();

	}
}
