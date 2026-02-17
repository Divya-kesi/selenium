package day20_ReadWriteDataExcel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataInSpecificRowAndCell {

	public static void main(String[] args) throws IOException {
		// create file in writing mode
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"//src//Test data//myfile_random.xlsx");
		//create workbook
		XSSFWorkbook workbook = new XSSFWorkbook();
		//create Sheet
		XSSFSheet sheet = workbook.createSheet("data_random");
		//create a Random Row
		XSSFRow row=sheet.createRow(3);  //third row
		XSSFCell cell=row.createCell(4);  //4th cell
		cell.setCellValue("Welcome");
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File is created..");
		
		
		
		
		
		
		

	}

}
