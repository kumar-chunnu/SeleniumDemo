package practiceWorksheet;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWritingDemo {

	public static void main(String[] args) throws IOException {

		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir") + "/TestData/WriteData.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Writer");
		
		XSSFRow row1 = sheet.createRow(0);
			row1.createCell(0).setCellValue("java");
			row1.createCell(1).setCellValue("19");
			row1.createCell(2).setCellValue("pankaj sir");
			
		XSSFRow row2=sheet.createRow(1);	
			row2.createCell(0).setCellValue("selenium");
			row2.createCell(1).setCellValue("4");
			row2.createCell(2).setCellValue("pavan sir");
		
		XSSFRow row3=sheet.createRow(2);	
			row3.createCell(0).setCellValue("postman");
			row3.createCell(1).setCellValue("4");
			row3.createCell(2).setCellValue("pavan sir");
	
			workbook.write(file);
			workbook.close();
			file.close();
			
			System.out.println("File created!......");
	}

}
