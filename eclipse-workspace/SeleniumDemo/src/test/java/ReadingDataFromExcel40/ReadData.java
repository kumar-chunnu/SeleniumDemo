package ReadingDataFromExcel40;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ReadData {

	public static void main(String[] args) throws IOException {

	FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/ExcelData/mydata.xlsx");
	
	XSSFWorkbook wb= new XSSFWorkbook(fis);
	
	XSSFSheet sheet=wb.getSheet("sheet1");//XSSFSheet sheet= wb.getSheetAt(0);
	
	int totalRows=sheet.getLastRowNum();
	int totalshells=sheet.getRow(1).getLastCellNum();
	
	System.out.println("Total no of rows :"+totalRows);
	System.out.println("Total no of columns :"+totalshells);
	
	
	
	
	
	
	
	
	}
}
