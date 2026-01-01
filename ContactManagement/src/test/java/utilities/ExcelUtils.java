package utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet ws;
	public static XSSFRow row;
	public static XSSFCell cell;
	
	
	public static int getRowCount(String xlfile, String xlsheet) throws IOException
	{
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		
		
		if (ws == null) {
	        wb.close();
	        fi.close();
	        throw new RuntimeException(
	            "Sheet '" + xlsheet + "' not found in Excel file"
	        );
	    }

	    int rowcount = ws.getLastRowNum() + 1;

	    wb.close();
	    fi.close();
	    return rowcount;
		
		
	
	}
	
	public static int getCellCount(String xlfile, String xlsheet, int rownum) throws IOException
	{
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rownum);
		
		
		 if (ws == null) {
		        wb.close();
		        fi.close();
		        throw new RuntimeException(
		            "Sheet '" + xlsheet + "' not found in Excel file" );
		       
		    }

		    XSSFRow row = ws.getRow(rownum);
		    int cellcount = (row != null) ? row.getLastCellNum() : 0;

		    wb.close();
		    fi.close();
		    return cellcount;
		
	}
	 
	public static String getCellData(String xlfile, String xlsheet, int rownum,int colnum) throws IOException
	{
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rownum);
		cell=row.getCell(colnum);
		
		
		XSSFRow row = ws.getRow(rownum);
	    if (row == null) {
	        wb.close();
	        fi.close();
	        return "";
	    }

	    XSSFCell cell = row.getCell(colnum);
	    if (cell == null) {
	        wb.close();
	        fi.close();
	        return "";
	    }
		
		String data;
		try {
		DataFormatter formatter=new DataFormatter();
			data=formatter.formatCellValue(cell);
		}catch(Exception e) {
			data="";
		}
		wb.close();
		fi.close();
		return data;
		
	}
	
	
	
	
	
	
	
	

	
	
	
}
