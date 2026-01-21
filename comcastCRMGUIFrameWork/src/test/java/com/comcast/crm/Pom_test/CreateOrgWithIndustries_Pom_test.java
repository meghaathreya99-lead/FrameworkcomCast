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

public class CreateOrgWithIndustries_Pom_test {
	public static void main(String[] args) throws Throwable {
		// read common data from properties file
		// Create Object
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		JavaUtility jlib = new JavaUtility();

		String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String USERNAME = flib.getDataFromPropertiesFile("username");
		String PASSWORD = flib.getDataFromPropertiesFile("password");

		// generate the random number
		// read test script data from excel file

		String orgName = elib.getDataFromExcel("org", 4, 2) + jlib.getRandomNumber();
		String indstries = elib.getDataFromExcel("org", 4, 3);
		//String type = elib.getDataFromExcel("org", 4, 4);

		WebDriver driver = null;

		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		// step1: login
		driver.get(URL);
		driver.manage().window().maximize();
		wlib.waitForPageLoad(driver);
		
		//login
		LoginPage lp = new LoginPage(driver);
	    lp.logintoapp(USERNAME, PASSWORD);
	    
	    //navigate to org
	    HomePage hp = new HomePage(driver);
		hp.getOrglnk().click();
		
		//create org
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();
		
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName, indstries, "malleswaram");
		
		//verify industri info
		OrganizationInformationPage oip = new OrganizationInformationPage(driver);
     	String actindustries = oip.getIndustryinfo().getText();
     	if (actindustries.equals(indstries)) {
			System.out.println(indstries + "information is verified ==PASS");
		} else {
			System.out.println(indstries + "information is not verified == FAIL");
		}
       hp.logout();
       driver.quit();
	}
}
