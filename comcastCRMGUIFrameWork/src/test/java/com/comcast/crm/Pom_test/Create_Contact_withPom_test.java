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
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;

public class Create_Contact_withPom_test {

public static void main(String[] args) throws Throwable {
		
		//Create Object
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
				
						
	  String BROWSER=flib.getDataFromPropertiesFile("browser");
	  String URL=flib.getDataFromPropertiesFile("url");
	  String USERNAME=flib.getDataFromPropertiesFile("username");
	  String PASSWORD=flib.getDataFromPropertiesFile("password");
				
				//generate the random number
				//read test script data from excel file
	  String lastName=elib.getDataFromExcel("contact", 1, 2) + jlib.getRandomNumber();

				 WebDriver driver=null;
		
		if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		else {
			driver =new ChromeDriver();
		}
		//step1: login 
		
		
		LoginPage lp = new LoginPage(driver);
	    lp.logintoapp(URL, USERNAME, PASSWORD);

	    HomePage hp = new HomePage(driver);
		hp.getContactslnk().click();

		ContactsPage cp = new ContactsPage(driver);
		cp.getCreateNewcontactBtn().click();
		
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createContact(lastName);
		
		//verify lastname
		ContactInfo_page cip= new ContactInfo_page(driver);
		 String actLastname = cip.getLastNameinfo().getText();
		if(actLastname.equals(lastName)) {
        	System.out.println(lastName  +  "information is verified ==PASS");
        }
        else {
        	System.out.println(lastName   +  "information is not verified == FAIL");
        }
       	         driver.quit();


		
		
}
}