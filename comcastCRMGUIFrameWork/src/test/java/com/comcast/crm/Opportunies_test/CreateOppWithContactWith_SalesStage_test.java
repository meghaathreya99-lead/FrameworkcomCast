package com.comcast.crm.Opportunies_test;

import java.io.FileInputStream;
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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateOppWithContactWith_SalesStage_test {
	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\mksri\\OneDrive\\Desktop\\scripdata\\commondata.properties");

		Properties pObj = new Properties();
		pObj.load(fis);

		String BROWSER = pObj.getProperty("browser");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("username");
		String PASSWORD = pObj.getProperty("password");

		// generate the random number
		Random random = new Random();
		int randomInt = random.nextInt(1000);

		// read test script data from excel file
		FileInputStream fis1 = new FileInputStream(
				"C:\\Users\\mksri\\OneDrive\\Desktop\\scripdata\\testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Opportunities");
		Row row = sh.getRow(7);
		String lastName = row.getCell(2).toString() + randomInt;
		String opporName = row.getCell(3).toString() + randomInt;
		String salesstage = row.getCell(4).toString();
		wb.close();

		WebDriver driver = null;

		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}

		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		//String parent = driver.getWindowHandle();
		driver.findElement(By.linkText("Contacts")).click();

		// step3:click on "create organization" Button
		driver.findElement(By.xpath("//img[contains(@title,'Create Contact...')]")).click();
		// step4: enter all the details & create new Organization
		driver.findElement(By.name("lastname")).sendKeys(lastName);
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();

		// verify the lastname
		String actLastname = driver.findElement(By.id("dtlview_Last Name")).getText();
		if (actLastname.equals(lastName)) {
			System.out.println(lastName + "information is verified ==PASS");
		} else {
			System.out.println(lastName + "information is not verified == FAIL");
		}
		// create Opportunities
		driver.findElement(By.linkText("Opportunities")).click();
		driver.findElement(By.xpath("//img[@title='Create Opportunity...']")).click();
		driver.findElement(By.name("potentialname")).sendKeys(opporName);

		WebElement relateTo = driver.findElement(By.id("related_to_type"));
		Select sel = new Select(relateTo);
		sel.selectByIndex(1);
		driver.findElement(By.xpath("(//img[@title='Select'])[1]")).click();
		// switch to child window
		Set<String> child = driver.getWindowHandles();
		Iterator<String> iter = child.iterator();
		while (iter.hasNext()) {
			String windowID = iter.next();
			driver.switchTo().window(windowID);

			String acturl = driver.getCurrentUrl();
			if (acturl.contains("module=Accounts&")) {
				break;
			}
		}
		driver.findElement(By.id("search_txt")).sendKeys(lastName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[contains(text(),'" + lastName + "')]")).click();
		
		// switch to Parent window
		
		  Set<String> parent=driver.getWindowHandles(); Iterator<String> iterparent=
		  parent.iterator(); while(iterparent.hasNext()) { String windowID =
		  iterparent.next(); driver.switchTo().window(windowID);
		  
		  String acturl = driver.getCurrentUrl();
		  if(acturl.contains("Potentials&action")) { break; } }
		 
		//driver.switchTo().window(parent);
		WebElement Sales = driver.findElement(By.name("sales_stage"));
		Select sel1 = new Select(Sales);
		sel1.selectByIndex(1);
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
		// verify the opportunityname info Expected result
		String actopporName = driver.findElement(By.className("dvtCellInfo")).getText();
		if (actopporName.trim().equals(opporName)) {
			System.out.println(opporName + "is created ==PASS1");
		} else {
			System.out.println(opporName + "is not created == FAIL1");
		}
		String actSalesStage = driver.findElement(By.id("dtlview_Sales Stage")).getText();
		if (actSalesStage.equals(salesstage)) {
			System.out.println(salesstage   + "information is verified ==PASS2");
		} else {
			System.out.println(salesstage   + "information is not verified == FAIL2");
		}

		driver.quit();
	}
}
