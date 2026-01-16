package com.comcast.crm.TestNg.Practice;

import org.testng.annotations.Test;
import com.comcast.crm.BaseTest.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.ContactInfo_page;
import com.comcast.crm.ObjectRepositoryUtility.ContactsPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewContactPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;

public class CreateContact_TestNg_test extends BaseClass {
	@Test
	public void createContactTest() throws Throwable {

		// read test script data from excel file
		String lastName = elib.getDataFromExcel("contact", 1, 2) + jlib.getRandomNumber();

		// step2:navigate contact module
		HomePage hp = new HomePage(driver);
		hp.getContactslnk().click();

		// step3:click on "create Contact" Button
		ContactsPage cp = new ContactsPage(driver);
		cp.getCreateNewcontactBtn().click();

		// enter details
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createContact(lastName);

		// verify lastname
		ContactInfo_page cip = new ContactInfo_page(driver);
		String actLastname = cip.getLastNameinfo().getText();
		if (actLastname.equals(lastName)) {
			System.out.println(lastName + "information is verified ==PASS");
		} else {
			System.out.println(lastName + "information is not verified == FAIL");
		}
	}
	
	
}