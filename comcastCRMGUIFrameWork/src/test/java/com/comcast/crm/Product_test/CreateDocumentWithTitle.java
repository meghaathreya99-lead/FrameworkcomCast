package com.comcast.crm.Product_test;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateDocumentWithTitle {
	public static void main(String[] args) throws Throwable {
		//read common data from properties file
	FileInputStream fis=new FileInputStream("C:\\Users\\mksri\\OneDrive\\Desktop\\scripdata\\commondata.properties");

	    Properties pObj =new Properties();
	    pObj.load(fis);
		
	    String BROWSER=pObj.getProperty("browser");
		String URL=pObj.getProperty("url");
		String USERNAME=pObj.getProperty("username");
		String PASSWORD=pObj.getProperty("password");
		
		//generate the random number
		Random random=new Random();
		int randomInt=random.nextInt(1000);

		//read test script data from excel file
		FileInputStream fis1=new FileInputStream("C:\\Users\\mksri\\OneDrive\\Desktop\\scripdata\\testScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		 Sheet sh =wb.getSheet("product");
		 Row row=sh.getRow(7);
		 String titleName=row.getCell(2).toString() + randomInt;
		 wb.close();
		
		 WebDriver driver=null;
		
		if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		//step1: login 
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		//create Product
		driver.findElement(By.linkText("Documents")).click();
		driver.findElement(By.xpath("//img[contains(@title,'Create Document...')]")).click();
		driver.findElement(By.name("notes_title")).sendKeys(titleName);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		//verify titlename
		String  acttitleName = driver.findElement(By.id("dtlview_Title")).getText();
	       if(acttitleName.equals(titleName)) {
	    	   System.out.println(titleName + "is created ==PASS");
	        }
	        else {
	        	System.out.println(titleName + "is not created == FAIL");
	        }
       driver.quit();

	}
}
