package day20_ReadWriteDataExcel;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDynamicDataIntoExcel {

	public static void main(String[] args) throws IOException {
		
		// 1) create/open a new excel file in writing mode
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"//src//Test data//myfile_dynamic.xlsx");
		
		//2) create new workbook
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		//3) create a new Worksheet/ Sheet
		XSSFSheet sheet=workbook.createSheet("DynamicData");
		
		// 4) get data from the user dynamically at the runtime
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter how many number of rows do you want to have? : ");
		int noOfRows=sc.nextInt();  //nextInt()- integer
		
		System.out.println("Enter how many number of cells/columns do you want to have? : ");
		int noOfCells=sc.nextInt();  //nextInt()- integer
		
		for(int r=0; r<=noOfRows; r++)  //outer for loop - Rows
		{
			//create a Row
			XSSFRow currentRow=sheet.createRow(r);
			
			for(int c=0; c<noOfCells; c++)  //inner for loop - cells in a particular row
			{
				XSSFCell cell=currentRow.createCell(c);
				cell.setCellValue(sc.next());
			}
		}
		
		workbook.write(file); //Writes/attach the workbook to the file
		
		workbook.close();
		file.close();
		
		System.out.println("File is created..");
		
		
		
		
		
		
		
		

	}

}
