package com.comcast.crm.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganizationPage {
	WebDriver driver;
	public CreatingNewOrganizationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="accountname")
	private WebElement orgNameEdit;
	
	//public WebDriver getDriver() {
		//return driver;
	//}
	@FindBy(name="ship_street")
	private WebElement shiptextEdit;
	
	@FindBy(name="industry")
	private WebElement industryDD;
	
	@FindBy(id ="phone")
	private WebElement phonenumberEdit;
	
	public WebElement getPhonenumberEdit() {
		return phonenumberEdit;
	}
	@FindBy(xpath ="//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	public WebElement getOrgNameEdit() {
		return orgNameEdit;
	}

	public WebElement getShiptextEdit() {
		return shiptextEdit;
	}

	public WebElement getIndustryDD() {
		return industryDD;
	}

	public WebElement getUsernameEdit() {
		return saveBtn;
}
	public void createorg(String orgName, String text) {
		orgNameEdit.sendKeys(orgName);
		shiptextEdit.sendKeys(text);
		saveBtn.click();
	}
	public void createorg1(String orgName, String text, String indstries) {
		orgNameEdit.sendKeys(orgName);
		shiptextEdit.sendKeys(text);
		
		Select sel = new Select(industryDD);
		sel.selectByVisibleText(indstries);
		saveBtn.click();	
	}
	public void createorg(String orgName, String text, String phoneNumber ) {
		orgNameEdit.sendKeys(orgName);
		shiptextEdit.sendKeys(text);
		phonenumberEdit.sendKeys(phoneNumber);
		saveBtn.click();
	}

}