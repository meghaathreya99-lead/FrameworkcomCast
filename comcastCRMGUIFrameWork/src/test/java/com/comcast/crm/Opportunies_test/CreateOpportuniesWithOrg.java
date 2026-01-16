package com.comcast.crm.Opportunies_test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOpportuniesWithOrg {
public static void main(String[] args) throws Throwable {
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
    Sheet sh =wb.getSheet("Opportunities");
	 Row row=sh.getRow(1);
	 String orgName=row.getCell(2).toString() + randomInt;
	 String opporName=row.getCell(3).toString() + randomInt;
	 wb.close();
	
	 WebDriver driver=null;
	
	if(BROWSER.equals("firefox")) {
		driver=new FirefoxDriver();
	}else if(BROWSER.equals("chrome")) {
		driver=new ChromeDriver();
	}else if(BROWSER.equals("edge")) {
		driver=new EdgeDriver();
	}

	driver.get(URL);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	driver.findElement(By.id("submitButton")).click();
	
	driver.findElement(By.linkText("Organizations")).click();
    //step3:click on "create organization" Button
	driver.findElement(By.xpath("//img[contains(@title,'Create Organization...')]")).click();
	//step4: enter all the details & create new Organization 
	driver.findElement(By.name("accountname")).sendKeys(orgName);
	driver.findElement(By.name("ship_street")).sendKeys("malleshwaram5");
	driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
	//verify Header msg
			String headerinfo =driver.findElement(By.xpath("//span[@class= 'dvHeaderText']")).getText();
	        if(headerinfo.contains(orgName)) {
	        	System.out.println(orgName + "is created ==PASS");
	        }
	        else {
	        	System.out.println(orgName + "is not created == FAIL");
	}

	driver.findElement(By.linkText("Opportunities")).click();
	driver.findElement(By.xpath("//img[@title='Create Opportunity...']")).click();
	driver.findElement(By.name("potentialname")).sendKeys(opporName);
	driver.findElement(By.xpath("(//img[@title='Select'])[1]")).click();
	//switch to child window
			Set<String> child=driver.getWindowHandles();
			Iterator<String> iter= child.iterator();
			while(iter.hasNext()) {
				String windowID = iter.next();
				driver.switchTo().window(windowID);
				
				String acturl = driver.getCurrentUrl();
				if(acturl.contains("module=Accounts&")) {
					break;
				}
			}
          driver.findElement(By.id("search_txt")).sendKeys(orgName);
          driver.findElement(By.name("search")).click();
          driver.findElement(By.xpath("//a[text() ='"+ orgName + "']")).click();
          
        //switch to Parent window	
  		Set<String> parent=driver.getWindowHandles();
  		Iterator<String> iterparent= parent.iterator();
  		while(iterparent.hasNext()) {
  			String windowID = iterparent.next();
  			driver.switchTo().window(windowID);
  			
  			String acturl = driver.getCurrentUrl();
  			if(acturl.contains("Potentials&action")) {
  				break;
  			}
  		}
  		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
  	   // verify the opportunityname info Expected result	
  		 String  actopporName = driver.findElement(By.className("dvtCellInfo")).getText();
  	     if(actopporName.trim().equals(opporName)) {
  	  	   System.out.println(opporName + "is created ==PASS1");
  	      }
  	      else {
  	      	System.out.println(opporName + "is not created == FAIL1");
  	      }
  	     driver.quit();
}
}
