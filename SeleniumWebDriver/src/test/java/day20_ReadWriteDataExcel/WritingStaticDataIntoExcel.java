package day20_ReadWriteDataExcel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel File---> Workbook-->Sheet-->Row-->Cell
public class WritingStaticDataIntoExcel {

	public static void main(String[] args) throws IOException {
		
		//1) open File in writing mode (create a new file)
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\src\\Test data\\myfile.xlsx");
		
		//2) create new Workbook
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		//3) create new Worksheet
		XSSFSheet sheet=workbook.createSheet("Data");
		
		//4) create first Row
		XSSFRow row1=sheet.createRow(0); //In Excel, row index start from '0'
		
		//5) create multiple Cells in the first row and update the data
		row1.createCell(0).setCellValue("Java");
		row1.createCell(1).setCellValue(19);
		row1.createCell(2).setCellValue("Automation");
		
		//6) create second Row
		XSSFRow row2=sheet.createRow(1);
		
		//7) create multiple Cells in the second row and update the data
		row2.createCell(0).setCellValue("Python");
		row2.createCell(1).setCellValue(3);
		row2.createCell(2).setCellValue("Automation");
				
		// 6) create third Row
		XSSFRow row3 = sheet.createRow(2);

		// 7) create multiple Cells in the third row and update the data
		row3.createCell(0).setCellValue("C#");
		row3.createCell(1).setCellValue(5);
		row3.createCell(2).setCellValue("Automation");
		
		//FileOutputStream you can create at the begining or at the end of the script
//		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\src\\Test data\\myfile.xlsx");
		
		workbook.write(file);
		
		workbook.close();
		file.close();
		
		System.out.println("File is created..");
		
		
		

	}

}
