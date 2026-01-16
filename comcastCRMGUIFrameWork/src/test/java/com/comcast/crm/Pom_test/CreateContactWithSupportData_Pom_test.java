package com.comcast.crm.Pom_test;
	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.ObjectRepositoryUtility.ContactInfo_page;
import com.comcast.crm.ObjectRepositoryUtility.ContactsPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewContactPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.LoginPage;
import com.comcast.crm.generic.WebdriverUtility.JavaUtility;
import com.comcast.crm.generic.WebdriverUtility.WebDriverUtility;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;

	public class CreateContactWithSupportData_Pom_test {
		public static void main(String[] args) throws Throwable {
		
		//Create Object
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		JavaUtility jlib = new JavaUtility();
		// common data from properties file						
		  String BROWSER=flib.getDataFromPropertiesFile("browser");
		  String URL=flib.getDataFromPropertiesFile("url");
		  String USERNAME=flib.getDataFromPropertiesFile("username");
		  String PASSWORD=flib.getDataFromPropertiesFile("password");
							
		//generate the random number
		//read test script data from excel file
		 String lastName=elib.getDataFromExcel("contact", 4, 2) + jlib.getRandomNumber();
		 
			 WebDriver driver=null;
			
			if(BROWSER.equals("firefox")) {
				driver=new FirefoxDriver();
			}else if(BROWSER.equals("chrome")) {
				driver=new ChromeDriver();
			}else if(BROWSER.equals("edge")) {
				driver=new EdgeDriver();
			}
			//step1: login 
			
			LoginPage lp = new LoginPage(driver);
		    lp.logintoapp(URL, USERNAME, PASSWORD);
			
			//step2:navigate organization module
		    HomePage hp = new HomePage(driver);
			hp.getContactslnk().click();
		    
		    //step3:click on "create organization" Button
			ContactsPage cp = new ContactsPage(driver);
			cp.getCreateNewcontactBtn().click();
			
			CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
			
			//step4: enter all the details & create new Organization 
		  //date object for start date
			String startDate = jlib.getSystemDateYYYYDDMM();
			//date object for end date
		    String endDate = jlib.getRequiredDateYYYYDDMM(30);
			
		    cncp.createContact(lastName, startDate, endDate);
		    cncp.saveContact();
			
			 ContactInfo_page cip = new ContactInfo_page(driver);
			String actStartDate =cip.getStartDateInfo().getText();
	        if(actStartDate.equals(startDate)) {
	        	System.out.println(startDate  +  "information is verified ==PASS");
	        }
	        else {
	        	System.out.println(startDate   +  "information is not verified == FAIL");
	        }
	        //verify   
	        String actEndDate =cip.getEndDateInfo().getText();
	        if(actEndDate.equals(endDate)) {
	        	System.out.println(endDate  +  "information is verified ==PASS");
	        }
	        else {
	        	System.out.println(endDate   +  "information is not verified == FAIL");
	        }
	          driver.quit();


	}
	}

