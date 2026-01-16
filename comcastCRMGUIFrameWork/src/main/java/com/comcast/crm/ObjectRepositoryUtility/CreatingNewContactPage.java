package com.comcast.crm.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactPage {
	WebDriver driver;
	public CreatingNewContactPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="lastname")
	private WebElement lastNameEdit;
	
	@FindBy(name="support_start_date")
	private WebElement startDateEdit;
	
	
	@FindBy(name="support_end_date")
	private WebElement endDateEdit;
	
	@FindBy(xpath ="//input[@name='account_name']/following-sibling::img")
	private WebElement selectOrgbtn;
	
	
	public WebElement getSelectOrgbtn() {
		return selectOrgbtn;
	}
	
		
	public WebElement getLastNameEdit() {
		return lastNameEdit;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	@FindBy(name="industry")
	private WebElement industryDD;
	
	@FindBy(xpath ="(//input[@title='Save [Alt+S]'])[1]")
	private WebElement saveBtn;

	
	public void createContact(String lastName) {
		lastNameEdit.sendKeys(lastName);
		
	}
public void createContactwithOrg(String lastName) {
	lastNameEdit.sendKeys(lastName);
	selectOrgbtn.click();
     
}
 public void createContact(String lastName, String startDate , String endDate ) {
	 lastNameEdit.sendKeys(lastName);
	 startDateEdit.clear();
	 startDateEdit.sendKeys(startDate);
	 endDateEdit.clear();
	 endDateEdit.sendKeys(endDate);
 }
 

public void clickOrgLookup() {
	// TODO Auto-generated method stub
	
}


public void saveContact() {
	saveBtn.click();
}


public WebElement getStartDateEdit() {
	return startDateEdit;
}


public WebElement getEndDateEdit() {
	return endDateEdit;
}


public WebElement getIndustryDD() {
	return industryDD;
}
}