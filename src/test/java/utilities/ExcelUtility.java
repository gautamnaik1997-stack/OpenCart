package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook wb;
	public  XSSFSheet ws;
	public XSSFRow row;
	public XSSFCell cell;
	public XSSFCellStyle style;
	String path;
	
	public ExcelUtility(String path){
		this.path=path;
	}
	
	public int rowCount(String sheetname) throws IOException {
		fi=new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		int totalrows = ws.getLastRowNum();
		wb.close();
		fi.close();
		return totalrows;
	}
	
	public int cellCount(String sheetname, int rownum) throws IOException {
		fi=new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		int totalcells = ws.getRow(rownum).getLastCellNum();
		wb.close();
		fi.close();
		return totalcells;
	}
	
	public String getSpecificCellData(String sheetname, int rownum, int cellnum) throws IOException {
		fi=new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		row= ws.getRow(rownum);
		cell = row.getCell(cellnum);
		String cellvalue;
		try {
		DataFormatter formatter = new DataFormatter();
		cellvalue = formatter.formatCellValue(cell);
		}
		catch(Exception e) {
			cellvalue = " ";
		}
		return cellvalue;
	}
	
	public void setSpecificCellData(String sheetname, int rownum, int cellnum, String celldata) throws IOException {
		File xlfile = new File(path);
		if(!xlfile.exists()) {
			wb=new XSSFWorkbook();
			fo=new FileOutputStream(path);
			wb.write(fo);		
		}
		
		fi=new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		
		if(wb.getSheetIndex(sheetname)==-1) {
			wb.createSheet();
		}
		ws = wb.getSheet(sheetname);
		if(ws.getRow(rownum)==null) {
			ws.createRow(rownum);
		}
		row= ws.getRow(rownum);
		cell =row.createCell(cellnum);
		cell.setCellValue(celldata);
		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}
	
	public void getAllValues(String sheetname, int rownum) throws IOException {
		fi=new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		int totalrows = ws.getLastRowNum();
		int totalcells = ws.getRow(rownum).getLastCellNum();
		
		String cellvalue;
		try {
		for(int r=0; r<=totalrows; r++) {
			row = ws.getRow(r);
			for(int c=0; c<=totalcells-1; c++) {
				cell = row.getCell(c);
				DataFormatter formatter = new DataFormatter();
				cellvalue = formatter.formatCellValue(cell);
				System.out.print(cellvalue + "\t");
			}
			System.out.println();
		}	
	}
		catch(Exception e) {
			cellvalue = "";
		}
	}
	public void setGreenColorCell(String sheetname, int rownum, int cellnum)throws IOException{
		fi=new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		row = ws.getRow(rownum);
		cell = row.getCell(cellnum);
		
		style=wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}
	
	public void setRedColorCell(String sheetname, int rownum, int cellnum)throws IOException{
		fi=new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		row = ws.getRow(rownum);
		cell = row.getCell(cellnum);
		
		style=wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}
}
