package com.comcast.crm.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.WebdriverUtility.WebDriverUtility;

public class LoginPage extends WebDriverUtility  {      //Rule-1 :create separate java class
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	public LoginPage() {
	
	}
	//Rule-2 :Object Identification
	@FindBy(name="user_name")
	private WebElement usernameEdit;
	
	@FindBy(name="user_password")
	private WebElement  passwordEdit;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;//Rule3: Object Initialization

	public WebElement getUsernameEdit() {
		return usernameEdit;
	}

	public WebElement getPasswordEdit() {
		return passwordEdit;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	//Rule 4: Object Encapsulation
	// rule5: Object Utilization

	public void logintoapp(String username, String password) {
		usernameEdit.sendKeys(username);
		passwordEdit.sendKeys(password);
	    loginBtn.click();
	}
	public void logintoapp(String url, String username, String password) {
  
	driver.manage().window().maximize();
	waitForPageLoad(driver);
	driver.get(url);
	usernameEdit.sendKeys(username);
	passwordEdit.sendKeys(password);
    loginBtn.click();
	}
}
