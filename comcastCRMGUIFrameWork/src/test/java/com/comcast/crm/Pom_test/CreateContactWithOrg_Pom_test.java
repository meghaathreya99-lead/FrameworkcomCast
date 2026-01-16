   package com.comcast.crm.Pom_test;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.ObjectRepositoryUtility.ContactInfo_page;
import com.comcast.crm.ObjectRepositoryUtility.ContactsPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewContactPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewOrganizationPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.LoginPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationInformationPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationsPage;
import com.comcast.crm.ObjectRepositoryUtility.SelectOrg_in_Contact;
import com.comcast.crm.generic.WebdriverUtility.JavaUtility;
import com.comcast.crm.generic.WebdriverUtility.WebDriverUtility;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;

public class CreateContactWithOrg_Pom_test {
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
	 String contactlastName=elib.getDataFromExcel("contact", 7, 3) + jlib.getRandomNumber();
	 String orgName =elib.getDataFromExcel("contact", 7, 2) + jlib.getRandomNumber();
	
		 
		//lauching the browser
		 WebDriver driver=null;
		
		if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		//step1: login 
		
		LoginPage lp =new LoginPage(driver);
		lp.logintoapp(URL, USERNAME, PASSWORD);
		//step2:navigate organization module
	    
		HomePage hp = new HomePage(driver);
		hp.getOrglnk().click();
		
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName, "malleshwaram");


		//verify Header msg
		OrganizationInformationPage oip = new OrganizationInformationPage(driver);
     	String actOrgName = oip.getHeaderMsg().getText();
		if(actOrgName.contains(orgName)) {
	    	   System.out.println(orgName + "is created == PASS");
	        }
	        else {
	        	System.out.println(orgName + "is not created == FAIL");
	        }

        
        //step 5: navigate to contact module
		
		hp.getContactslnk().click();

		ContactsPage cp = new ContactsPage(driver);
		cp.getCreateNewcontactBtn().click();
		
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createContactwithOrg(contactlastName);
	
		
		//switch to child window
		wlib.switchToTabOnUrl(driver, "module=Accounts");
	  
		//to search the orgname in search textfield
		SelectOrg_in_Contact selorg = new SelectOrg_in_Contact(driver);
		selorg.selectOrg(orgName);
		driver.findElement(By.xpath("//a[text() ='"+ orgName + "']")).click();
		//switch to Parent window	
		wlib.switchToTabOnUrl(driver, "Contacts&action");
		cncp.saveContact();
	
       //verify Header msg Expected Result
		ContactInfo_page cip = new ContactInfo_page(driver);
			String headerinfo =cip.getHeaderMsg().getText();

			//String headerinfo =driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
	        if(headerinfo.contains(contactlastName)) {
	        	System.out.println(contactlastName + "is created ==PASS");
	        }
	        else {
	        	System.out.println(contactlastName + "is not created == FAIL");
	        }
	   // verify the Header Orgname info Expected result	
	 String  actorgName = cip.getOrgInfo().getText();
     if(actorgName.trim().equals(orgName)) {
  	   System.out.println(orgName + "is created ==PASS");
      }
      else {
      	System.out.println(orgName + "is not created == FAIL");
      }
        driver.quit();
	}
}
	

		