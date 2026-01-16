package practice.test;

	import java.io.IOException;
	import java.time.Duration;

	import org.apache.poi.EncryptedDocumentException;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

import com.comcast.crm.generic.fileUtility.ExcelUtility;

	public class Sampledataprovider extends ExcelUtility{
	    @Test(dataProvider = "getData")
	    public void sampledataprovider(String brandName, String productName) {

	        ChromeOptions option = new ChromeOptions();
	        option.addArguments("--disable-notifications");

	        WebDriver driver = new ChromeDriver(option);
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        driver.manage().window().maximize();

	        driver.get("https://www.amazon.in");

	        // Search product
	        driver.findElement(By.id("twotabsearchtextbox"))
	              .sendKeys(brandName, Keys.ENTER);

	        // Capture product price (stable xpath)
	        String xpath =
	            "//span[contains(text(),'" + productName + "')]" +
	            "/ancestor::div[@data-component-type='s-search-result']" +
	            "//span[@class='a-price-whole']";

	        String price = driver.findElement(By.xpath(xpath)).getText();
	        System.out.println(productName + " Price: " + price);

	        driver.quit();
	    }

	    @DataProvider
	    public Object[][] getData() throws EncryptedDocumentException, IOException {

	        ExcelUtility elib = new ExcelUtility();
	        int rowCount = elib.getRowCount("prod");

	        Object[][] objArr = new Object[rowCount][2];
                  
               for (int i = 0; i < rowCount; i++) { 
            	   objArr[i][0] = elib.getDataFromExcel("prod", i+1, 0);
            	   objArr[i][1] = elib.getDataFromExcel("prod", i+1, 1);
			  }
			 
	        return objArr;
	    }
	}


