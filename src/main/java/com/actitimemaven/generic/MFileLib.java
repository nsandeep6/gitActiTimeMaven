package com.actitimemaven.generic;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

// FILE LIB--HERE WE WRITE THE CLASSES TO READ AND MODIFY THE DATA //
public class MFileLib {
	static String pathP="D:\\KODINGTREE\\ActiTimeProj\\ActiTimeMaven\\src\\test\\resources\\data\\commondata.property";
	static String pathE="D:\\KODINGTREE\\ActiTimeProj\\ActiTimeMaven\\src\\test\\resources\\data\\comndata.xlsx";
// READING THE DATA FROM PROPERTY FILE //
public String readpropdata(String key) throws IOException
{	
	FileInputStream fis=new FileInputStream(pathP);
	
	Properties p=new Properties();
	p.load(fis);
	
	String data = p.getProperty(key);
	return data;

}
//READING THE DATA FROM EXCEL FILE //
public String readexceldata(String sheetname,int rowno,int cellno) throws EncryptedDocumentException, IOException 
{
	FileInputStream fis=new FileInputStream(pathE);
	Workbook wb = WorkbookFactory.create(fis);
	String data=wb.getSheet(sheetname).getRow(rowno).getCell(cellno).getStringCellValue();
	return data;
}


}