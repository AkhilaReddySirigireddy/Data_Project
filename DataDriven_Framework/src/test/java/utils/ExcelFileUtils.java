package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileUtils {
	XSSFWorkbook wb;
	//write constructor toread pathof excel file
	public  ExcelFileUtils(String Excelpath) throws Throwable {
		FileInputStream fi=new FileInputStream(Excelpath);
		wb=new XSSFWorkbook(fi);
		
	}
	//method to countno of rows in a sheet
	public int rowCount(String sheetname) {
		return wb.getSheet(sheetname).getLastRowNum();
		
		
		
	}
	//method to read cell data
	public String getCellData(String sheetName,int row,int column) {
		String data="";
		if(wb.getSheet(sheetName).getRow(row).getCell(column).getCellType()==CellType.NUMERIC) {
			int celldata=(int) wb.getSheet(sheetName).getRow(row).getCell(column).getNumericCellValue();
			data=String.valueOf(celldata);
			
		}
		else {
			data=wb.getSheet(sheetName).getRow(row).getCell(column).getStringCellValue();
			
		}
		return data;
	}
	//method for writing results
	public void setCellData(String sheetname,int row,int column,String status,String writeexcel) throws IOException {
		//get sheet from wb
		XSSFSheet ws=wb.getSheet(sheetname);
		//get row from sheet
		XSSFRow rownum=ws.getRow(row);
		//create a cell in row
		XSSFCell cell=rownum.createCell(column);
		//write status
		cell.setCellValue(status);
		if(status.equalsIgnoreCase("pass")) {
			XSSFCellStyle style=wb.createCellStyle();
			XSSFFont font=wb.createFont();
			font.setBold(true);
			style.setFont(font);
			style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			rownum.getCell(column).setCellStyle(style);
			
		}
		else if(status.equalsIgnoreCase("fail")) {
			XSSFCellStyle style=wb.createCellStyle();
			XSSFFont font=wb.createFont();
			font.setBold(true);
			style.setFont(font);
			style.setFillForegroundColor(IndexedColors.RED.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			rownum.getCell(column).setCellStyle(style);
			
		}
		FileOutputStream fo=new FileOutputStream(writeexcel);
		wb.write(fo);
		
		
		
	}
//	//Aproach 2
//	public static void main(String[] args) throws Throwable {
//		ExcelFileUtils xl=new ExcelFileUtils("C:\\Users\\Hari Krishna Reddy\\Documents\\Myfile.xlsx");
//		int rc=xl.rowCount("Emp");
//		System.out.println(rc);
//		for(int i=1;i<=rc;i++) {
//			String fname=xl.getCellData("Emp", i, 0);
//			String Mname=xl.getCellData("Emp", i, 1);
//			String Lname=xl.getCellData("Emp", i, 2);
//			String eid=xl.getCellData("Emp", i, 3);
//			System.out.println(fname + " " +Mname + " " +Lname +" " + eid);
//			//xl.setCellData("emp", i, 4,"pass", "c:Results.xls");
//			xl.setCellData("Emp", i, 4,"FAIL", "C:\\Users\\Hari Krishna Reddy\\Documents\\Results.xlsx");
//			
//		}
	
}

