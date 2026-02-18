package Utility_Files;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String sheetname,int rownum,int cellnum) throws Exception{
		FileInputStream fis = new FileInputStream("C:\\Users\\Thiyaneshwaran\\Desktop\\MavenFiles\\MyProjectData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		String data = sh.getRow(rownum).getCell(cellnum).toString();
		
		return data;
	}
	public int getRowCount(String sheetname) throws Exception {
		FileInputStream fis = new FileInputStream("C:\\Users\\Thiyaneshwaran\\Desktop\\MavenFiles\\MyProjectData.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		int rowcount = wb.getSheet(sheetname).getLastRowNum();
		 return rowcount;
		
	}
	public void setDataIntoExcel(String sheeetname,int rownum,int celnum) throws Exception {
		FileInputStream fis = new FileInputStream("C:\\Users\\Thiyaneshwaran\\Desktop\\MavenFiles\\MyProjectData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheeetname).getRow(rownum).createCell(celnum);
		
		FileOutputStream fos = new FileOutputStream("./Resource/detail");
		wb.write(fos);
		wb.close();
		
	}

}
