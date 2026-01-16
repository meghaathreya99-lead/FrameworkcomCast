package com.comcast.crm.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	

	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Organizations")
	private WebElement orglnk;
	
	@FindBy(linkText="Contacts")
	private WebElement contactslnk;
	
	
	@FindBy(linkText="Products")
	private WebElement productslnk;

	public WebElement getProductslnk() {
		return productslnk;
	}

	@FindBy(linkText="More")
	private WebElement morelnk;
	
	@FindBy(linkText="Sign Out")
	private WebElement signoutlnk;
	
	@FindBy(xpath ="//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminimg;
	
	@FindBy(linkText="Campaigns")
	private WebElement compaignlnk;
	
	public WebDriver getDriver() {
		return driver;
	}
	

	public WebElement getOrglnk() {
		return orglnk;
	}

	public WebElement getContactslnk() {
		return contactslnk;
	}

	public WebElement getMorelnk() {
		return morelnk;
	}

	public WebElement getCompaignlnk() {
		return compaignlnk;
	}
//business librabries
	public void navigateTocampaignlnk() {
		Actions act = new Actions(driver);
	  act.moveToElement(morelnk).perform();
	  compaignlnk.click();
	}
	public void logout() {
		if(driver!=null) {
	Actions act =new Actions(driver);
	act.moveToElement(adminimg).perform();
	signoutlnk.click();
		}
	}
}
