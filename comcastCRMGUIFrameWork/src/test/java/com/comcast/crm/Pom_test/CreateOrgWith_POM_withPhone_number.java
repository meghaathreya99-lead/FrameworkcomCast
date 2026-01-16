package com.comcast.crm.Pom_test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.ObjectRepositoryUtility.CreatingNewOrganizationPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.LoginPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationsPage;
import com.comcast.crm.generic.WebdriverUtility.JavaUtility;
import com.comcast.crm.generic.WebdriverUtility.WebDriverUtility;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;

public class CreateOrgWith_POM_withPhone_number {
	public static void main(String[] args) throws Throwable {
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

		String orgName = elib.getDataFromExcel("org", 7, 2) + jlib.getRandomNumber();
		String phoneNumber = elib.getDataFromExcel("org", 7, 3);

		WebDriver driver = null;

		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		// step1: login
		driver.get(URL);
		driver.manage().window().maximize();
		wlib.waitForPageLoad(driver);
		LoginPage lp = new LoginPage(driver);
	    lp.logintoapp(USERNAME, PASSWORD);
	    
	    
		// step2:navigate organization module
	    HomePage hp = new HomePage(driver);
		hp.getOrglnk().click();

		// step3:click on "create organization" Button
		
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName, "mallesh", phoneNumber);
	

		// verify the industries and type info
		String actPhonenumber = driver.findElement(By.id("dtlview_Phone")).getText();
		if (actPhonenumber.equals(phoneNumber)) {
			System.out.println(phoneNumber + "information is verified ==PASS");
		} else {
			System.out.println(phoneNumber + "information is not verified == FAIL");
		}
		driver.quit();
	}
}
