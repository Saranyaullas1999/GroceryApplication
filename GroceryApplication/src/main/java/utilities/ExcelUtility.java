package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtility {
	static FileInputStream f;//read the excel file from the system
	static XSSFWorkbook w;//represent the entire excel workbook
	static XSSFSheet sh;// represent any sheet in the excel
	
	public static String readStringData(int row,int col, String sheet) throws IOException{//read the string data means first column
		f = new FileInputStream(Constant.TESTDATA);//open the excel in that given location
		w = new XSSFWorkbook(f);//with the help of apachepoi we can load the excel file to the memory
		sh = w.getSheet(sheet);//select the sheetname,sheet1 from the workbook
		XSSFRow r = sh.getRow(row);//to get the row based on the rownumber passed as a argument(parameter)
		XSSFCell c = r.getCell(col);//get the details in the column
		return c.getStringCellValue();//return the string/text format from that cell
	}
	
	public static String readIntegerData(int row, int col,String sheet) throws IOException{//read the integer data means second column
		f = new FileInputStream(Constant.TESTDATA);//open the excel in that given location
		w = new XSSFWorkbook(f);//with the help of apachepoi we can load the excel file to the memory
		sh = w.getSheet(sheet);//select the sheetname,sheet1 from the workbook
		XSSFRow r = sh.getRow(row);//to get the row based on the rownumber passed as a argument(parameter)
		XSSFCell c = r.getCell(col);//get the details in the column
		int val = (int) c.getNumericCellValue();//convert double to int using typecasting(convert the a datatype from another datatype)
		return String.valueOf(val);// convert int to string using valueOf() method
	}

}
