package practiceWorksheet;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWritingDynamic {

	public static void main(String[] args) throws IOException {

		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir") + "/TestData/Dynamic.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Dynamic");
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("How many row ?");
		int noOfRows=sc.nextInt();
		
		System.out.println("How many columns ?");
		int noOfColumns=sc.nextInt();
		
		for(int r=1;r<=noOfRows;r++)
		{
			XSSFRow current_row=sheet.createRow(r);
		
			for(int c=0;c<noOfColumns;c++)
			{
				XSSFCell cell=current_row.createCell(c);
				cell.setCellValue(sc.next());
			}
		}
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File created!......");
	}
}
