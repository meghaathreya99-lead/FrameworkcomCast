package com.comcast.crm.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfo_page {
	WebDriver driver;
	public ContactInfo_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(className ="dvHeaderText")
	private WebElement headerMsg;
	
	@FindBy(id ="dtlview_Last Name")
	private WebElement lastNameinfo;
	
	@FindBy(id = "dtlview_Support Start Date")
	private WebElement startDateInfo;
	
	@FindBy(id = "dtlview_Support End Date")
	private WebElement endDateInfo;
	
	public WebElement getStartDateInfo() {
		return startDateInfo;
	}

	public WebElement getEndDateInfo() {
		return endDateInfo;
	}
	@FindBy(id = "mouseArea_Organization Name")
	private WebElement OrgInfo;
	
	public WebElement getOrgInfo() {
		return OrgInfo;
	}

	public WebElement getHeaderMsg() {
		return headerMsg;
	}

	
	public WebElement getLastNameinfo() {
		return lastNameinfo;
	}

}
