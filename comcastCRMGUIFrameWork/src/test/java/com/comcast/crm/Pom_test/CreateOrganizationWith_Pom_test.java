package com.comcast.crm.Pom_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import com.comcast.crm.ObjectRepositoryUtility.CreatingNewOrganizationPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.LoginPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationInformationPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationsPage;
import com.comcast.crm.generic.WebdriverUtility.JavaUtility;
import com.comcast.crm.generic.WebdriverUtility.WebDriverUtility;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;

public class CreateOrganizationWith_Pom_test {
	public static void main(String[] args) throws Throwable {
		
		//Create Object
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		JavaUtility jlib = new JavaUtility();
		
				
	    String BROWSER=flib.getDataFromPropertiesFile("browser");
		String URL=flib.getDataFromPropertiesFile("url");  
		String USERNAME=flib.getDataFromPropertiesFile("username");
		String PASSWORD=flib.getDataFromPropertiesFile("password");
		
		//generate the random number
		//read test script data from excel file
		
		String orgName=elib.getDataFromExcel("org", 1, 2) + jlib.getRandomNumber();
		
		
		 WebDriver driver=null;
		
		if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		//step1: login 
	
		driver.manage().window().maximize();
		wlib.waitForPageLoad(driver);
		
		LoginPage lp = new LoginPage(driver);
	    lp.logintoapp(URL, USERNAME, PASSWORD);;

		//step2:navigate organization module
		HomePage hp = new HomePage(driver);
		hp.getOrglnk().click();
	   // driver.findElement(By.linkText("Organizations")).click();
	    
	    //step3:click on "create organization" Button
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();
		//driver.findElement(By.xpath("//img[contains(@title,'Create Organization...')]")).click();
		//step4: enter all the details & create new Organization 
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName, "malleshwaram");
	
		/*
		 * driver.findElement(By.name("accountname")).sendKeys(orgName);
		 * driver.findElement(By.name("ship_street")).sendKeys("malleshwaram5");
		 * driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		 */		
		          // verify  Header OrgName info Expected Result
     	OrganizationInformationPage oip = new OrganizationInformationPage(driver);
     	String actorgName = oip.getHeaderMsg().getText();
		if(actorgName.contains(orgName)) {
	    	   System.out.println(orgName + "is created == PASS");
	        }
	        else {
	        	System.out.println(orgName + "is not created == FAIL");
	        }
		//hp.logout();
	       driver.quit();
	       }
	}
