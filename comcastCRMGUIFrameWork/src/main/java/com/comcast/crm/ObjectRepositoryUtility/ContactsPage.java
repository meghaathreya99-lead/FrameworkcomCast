package com.comcast.crm.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
	WebDriver driver;
	public ContactsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
}
	@FindBy(xpath = "//img[contains(@title,'Create Contact...')]")
	private WebElement createNewcontactBtn;
	
	
	
	@FindBy(name="search_field")
	private WebElement searchDD;
	


	
	public WebElement getCreateNewcontactBtn() {
		return createNewcontactBtn;
	}
	@FindBy(name="search_text")
	private WebElement searchtext;
	

}
