package com.comcast.crm.OrgTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.WebdriverUtility.JavaUtility;
import com.comcast.crm.generic.WebdriverUtility.WebDriverUtility;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;

public class CreateOrganization_With_Industies_test {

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
		String type = elib.getDataFromExcel("org", 4, 4);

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
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();

		// step2:navigate organization module
		driver.findElement(By.linkText("Organizations")).click();
		// step3:click on "create organization" Button
		driver.findElement(By.xpath("//img[contains(@title,'Create Organization...')]")).click();
		// step4: enter all the details & create new Organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.name("ship_street")).sendKeys("malleshwaram5");
		WebElement wbsel1 = driver.findElement(By.name("industry"));
		wlib.selectByText(wbsel1, indstries);

		WebElement wbsel2 = driver.findElement(By.name("accounttype"));
		wlib.selectByText(wbsel2, type);

		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();

		// verify the industries and type info
		String actindustries = driver.findElement(By.id("dtlview_Industry")).getText();
		if (actindustries.equals(indstries)) {
			System.out.println(indstries + "information is verified ==PASS");
		} else {
			System.out.println(indstries + "information is not verified == FAIL");
		}
		String actType = driver.findElement(By.id("dtlview_Type")).getText();
		if (actType.equals(type)) {
			System.out.println(type + "information is verified ==PASS");
		} else {
			System.out.println(type + "information is not verified == FAIL");
		}
		driver.quit();
	}
}
