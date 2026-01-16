package com.comcast.crm.ObjectRepositoryUtility;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectOrg_in_Contact {

	WebDriver driver;
	public SelectOrg_in_Contact(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name ="search_text")
	private WebElement orgEdit;
	

   @FindBy(name="search")
   private WebElement searchbtn;
  
   public WebElement getOrgEdit() {
	return orgEdit;
   }


   public WebElement getSearchbtn() {
	return searchbtn;
   }
   
   public void selectOrg(String orgName) {
	   orgEdit.sendKeys(orgName);
	   searchbtn.click();
   }


   public void searchOrg(String orgName) {
	// TODO Auto-generated method stub
	
   }
   
}