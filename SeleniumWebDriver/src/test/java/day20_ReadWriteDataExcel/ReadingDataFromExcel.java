package day20_ReadWriteDataExcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel File-->Workbook-->Sheet-->Row-->Cell
public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		
		//1) open the Excel file in the reading mode.
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\src\\Test data\\data.xlsx");
		
		//2) open the workbook from the Excel file.
		XSSFWorkbook workbook=new XSSFWorkbook(file);
		
		//3) open specific sheet from Workbook
//		XSSFSheet sheet=workbook.getSheet("Sheet1");
		XSSFSheet sheet=workbook.getSheetAt(0);
		
		//4) find number of Rows in a particular Sheet
		int totalRows=sheet.getLastRowNum();    //5 In excel ,Rows index starts from '0'
		
		//5) find number of Cells in particular Row.
		int totalCells=sheet.getRow(0).getLastCellNum();  //4 In excel, Cells index starts from '1'
		
		System.out.println("Number of Rows: "+totalRows);  //5
		System.out.println("Number of Cells: "+ totalCells);  //4
		
		//Reading Data from Excel Sheet
		for(int r=0; r<=totalRows; r++)     //outer for loop - Rows  //In java, rows index starts from '0'
		{
			XSSFRow currentRow=sheet.getRow(r);  //get particular row
			
			//inner for loop - reading data from cells in particular row
			for(int c=0; c<totalCells; c++)   //inner for loop - Cells/Columns //In java, columns index starts from '0'
			{
				//combined stmt
//				currentRow.getCell(c).toString();   //getCell() - return particular cell //toString() - return data from particular cell
				
				//extract cell store in variable, then get the data from cell
				XSSFCell cell=currentRow.getCell(c);
				System.out.print(cell.toString()+"\t");   //print in same line with tab space
				
			}
			System.out.println();    //print in next line 
		}
		workbook.close();
		file.close();
		
		
		
		
		
		
		
		

	}

}
