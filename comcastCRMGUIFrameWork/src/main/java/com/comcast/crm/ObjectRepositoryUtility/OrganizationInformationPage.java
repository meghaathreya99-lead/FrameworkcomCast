package com.comcast.crm.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInformationPage {
	WebDriver driver;
	public OrganizationInformationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath ="//span[@class='dvHeaderText']")
	private WebElement headerMsg;
	
	@FindBy(id ="dtlview_Industry")
	private WebElement industryinfo;
	
	public WebElement getIndustryinfo() {
		return industryinfo;
	}

	public WebElement getHeaderMsg() {
		return headerMsg;
	}
	
}
