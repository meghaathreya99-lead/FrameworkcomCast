package practiceNinza_Hrm_Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver driver;
	public Loginpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(name="username")
	private WebElement usernameEdit;
	
	@FindBy(name="password")
	private WebElement  passwordEdit;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement signupBtn;
	
	
	public void signup(String username, String password) {
		  
	}
}
