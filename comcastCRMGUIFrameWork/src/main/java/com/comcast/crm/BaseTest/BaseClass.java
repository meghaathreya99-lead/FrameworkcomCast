package com.comcast.crm.BaseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
  
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.LoginPage;
import com.comcast.crm.generic.WebdriverUtility.JavaUtility;
import com.comcast.crm.generic.WebdriverUtility.UtilityClassObject;
import com.comcast.crm.generic.WebdriverUtility.WebDriverUtility;
import com.comcast.crm.generic.databaseUtility.DataBaseUtility;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;

public class BaseClass {

	//Create Object
	public FileUtility flib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	public DataBaseUtility dlib= new DataBaseUtility();
	public WebDriverUtility wlib = new WebDriverUtility();   
	public WebDriver driver=null;
	public static WebDriver sdriver=null;

	HomePage hp;
	
	@BeforeSuite(groups = {"smokeTest" , "regressionTest"})
	public void configBS() {
		System.out.println("====connect to DB , Report Config===");
		dlib.getDBConnection();
				}
	
	
	//@Parameters("BROWSER")
	@BeforeClass(groups = {"smokeTest" , "regressionTest"})
	public void configBC() throws Throwable {
		System.out.println("===Launch the Browser===");
	//	String BROWSER = browser;
		String BROWSER =  flib.getDataFromPropertiesFile("browser");
		if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else {
			driver = new ChromeDriver();
		}
		sdriver = driver;
		hp = new HomePage(driver);
		UtilityClassObject.setDriver(driver);
}

	@BeforeMethod(groups = {"smokeTest" , "regressionTest"})
	public void configBM() throws Throwable {
		System.out.println("===Login==");
		String URL=flib.getDataFromPropertiesFile("url");
		String USERNAME=flib.getDataFromPropertiesFile("username");
		String PASSWORD=flib.getDataFromPropertiesFile("password");

		LoginPage lp =new LoginPage(driver);
		lp.logintoapp(URL, USERNAME, PASSWORD);
	}

	@AfterMethod(groups = {"smokeTest" , "regressionTest"})
	public void configAM() {
		System.out.println("===Logout===");
		
		hp.logout();
	}
	
	@AfterClass(groups = {"smokeTest" , "regressionTest"})
	public void configAC() {
		System.out.println("===Close the BROWSER===");
		driver.quit();
	}
	@AfterSuite(groups = {"smokeTest" , "regressionTest"})
	public void configAS() throws Throwable {
		System.out.println("====close DB , Report backup=====");
		dlib.closeDbConnection();
		

	}
	
}

