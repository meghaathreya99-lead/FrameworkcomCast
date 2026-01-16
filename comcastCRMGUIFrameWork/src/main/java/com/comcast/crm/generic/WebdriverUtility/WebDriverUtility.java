package com.comcast.crm.generic.WebdriverUtility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	public void waitForPageLoad(WebDriver driver) { 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	public void waitForElementPresent(WebDriver driver , WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void switchToTabOnUrl(WebDriver driver , String partialUrl) {
		Set<String> child=driver.getWindowHandles();
		Iterator<String> iter= child.iterator();
		while(iter.hasNext()) {
			String windowID = iter.next();
			driver.switchTo().window(windowID);
			
			String acturl = driver.getCurrentUrl();
			if(acturl.contains(partialUrl)) {
				break;
			}
		}
	}
	
	public void switchToTabOnTitle(WebDriver driver , String partialTitle) {
	    Set<String> windows = driver.getWindowHandles();
	    for(String win : windows) {
	        driver.switchTo().window(win);
	        if(driver.getTitle().contains(partialTitle)) {
	            break;
	        }
	    }
	}



	public void switchToFrame(WebDriver driver , int index) {
		driver.switchTo().frame(index);
	}

	public void switchToFrame(WebDriver driver , String nameId) {
		driver.switchTo().frame(nameId);
	}

	public void switchToFrame(WebDriver driver , WebElement element) {
		driver.switchTo().frame(element);
	}

	public void switchToAlertAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	public void switchToAlertDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	public void selectByText(WebElement element , String text) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
     }
	public void selectByIndex(WebElement element , int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
     }

	public void actionsMousemoveonElement( WebDriver driver, WebElement element ) {
		Actions act = new  Actions(driver);
		act.moveToElement(element).perform();
	}
	public void actionsForDoubleClick( WebDriver driver, WebElement element ) {
		Actions act = new  Actions(driver);
		act.doubleClick().perform();
		
	}
}

