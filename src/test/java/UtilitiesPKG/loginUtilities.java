package UtilitiesPKG;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class loginUtilities {
	public static String getcellvalue(String x1,String sheet,int r,int c) throws IOException {
	      FileInputStream fi=new FileInputStream(x1);
	      XSSFWorkbook wb=new XSSFWorkbook(fi);
	      XSSFCell cell=wb.getSheet(sheet).getRow(r).getCell(c);
	      
	      if(cell.getCellType()==CellType.STRING) {
	    	  return cell.getStringCellValue();
	      }
	      else {
	    	  return cell.getRawValue();
	      }
		
	}
	public static int getrowcount(String x1,String sheet) throws IOException {
		FileInputStream  fi=new FileInputStream(x1);
		XSSFWorkbook wb= new XSSFWorkbook(fi);
		return wb.getSheet(sheet).getLastRowNum();
	}

}
