package com.comcast.crm.generic.fileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
public String getDataFromExcel(String SheetName, int rowNum, int celNum) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./configAppData/scripdata/testScriptData.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	String data = wb.getSheet(SheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
	wb.close();
	 	return data;
	 	}
public int getRowCount(String SheetName) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./configAppData/scripdata/testScriptData.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	int rowCount = wb.getSheet(SheetName).getLastRowNum();
	wb.close();
	 	return rowCount;
}
public void setDataFromExcel(String SheetName, int rowNum, int celNum, String data ) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./configAppData/scripdata/testScriptData.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	 wb.getSheet(SheetName).getRow(rowNum).createCell(celNum);
	 FileOutputStream fos = new FileOutputStream("./configAppData/scripdata/testScriptData.xlsx");
	 wb.write(fos);
	 wb.close();
}
}
