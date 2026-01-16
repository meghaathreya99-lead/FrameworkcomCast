package com.comcast.crm.Contact_TestNg;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.BaseTest.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.ContactInfo_page;
import com.comcast.crm.ObjectRepositoryUtility.ContactsPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewContactPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewOrganizationPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationInformationPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationsPage;
import com.comcast.crm.ObjectRepositoryUtility.SelectOrg_in_Contact;

public class Contact_TestNg_test extends BaseClass {
	
	@Test(groups = "smokeTest")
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
		cncp.saveContact();
		// verify lastname
		ContactInfo_page cip = new ContactInfo_page(driver);
		String actLastname = cip.getLastNameinfo().getText();
       if (actLastname.equals(lastName)) {
			System.out.println(lastName + "information is verified ==PASS");
		} else {
			System.out.println(lastName + "information is not verified == FAIL");
		}
	}

	@Test(groups = "regressionTest")
	public void createContactWithOrgTest() throws Throwable {

		// read test script data from excel file
		String lastName = elib.getDataFromExcel("contact", 7, 3) + jlib.getRandomNumber();
		String orgName = elib.getDataFromExcel("contact", 7, 2) + jlib.getRandomNumber();

		// lauching the browser
		// step1: login
		// step2:navigate organization module
		HomePage hp = new HomePage(driver);
		hp.getOrglnk().click();
		// driver.findElement(By.linkText("Organizations")).click();

		// step3:click on "create organization" Button
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName, "malleshwaram");

		// verify Header msg
		OrganizationInformationPage oip = new OrganizationInformationPage(driver);
		String actheaderorgName = oip.getHeaderMsg().getText();
		if (actheaderorgName.contains(orgName)) {
			System.out.println(orgName + "is created ==PASS");
		} else {
			System.out.println(orgName + "is not created == FAIL");
		}

		// step 5: navigate to contact module
		hp.getContactslnk().click();

		ContactsPage cp = new ContactsPage(driver);
		cp.getCreateNewcontactBtn().click();

		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createContactwithOrg(lastName);

		// switch to child window
		wlib.switchToTabOnUrl(driver, "module=Accounts");

		// to search the orgname in search text
		SelectOrg_in_Contact selorg = new SelectOrg_in_Contact(driver);
		selorg.selectOrg(orgName);
		driver.findElement(By.xpath("//a[text() ='" + orgName + "']")).click();
		// switch to Parent window
		wlib.switchToTabOnUrl(driver, "Contacts&action");
		cncp.saveContact();
		// verify Header msg Expected Result
		ContactInfo_page cip = new ContactInfo_page(driver);
		String headerinfo = cip.getHeaderMsg().getText();
		boolean status = headerinfo.contains(lastName);
		Assert.assertEquals(status, true);
		
		/*
		 * if (headerinfo.contains(lastName)) { System.out.println(lastName +
		 * "is created ==PASS"); } else { System.out.println(lastName +
		 * "is not created == FAIL"); }
		 */		// verify the Header Orgname info Expected result
		String actorgName = cip.getOrgInfo().getText();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actorgName, orgName);
		
		/*
		 * if (actorgName.trim().equals(orgName)) { System.out.println(orgName +
		 * "is created ==PASS"); } else { System.out.println(orgName +
		 * "is not created == FAIL"); }
		 */
	}

	@Test(groups = "regressionTest")
	public void createcontactWithDatetest() throws Throwable {

		// read test script data from excel file
		String lastName = elib.getDataFromExcel("contact", 4, 2) + jlib.getRandomNumber();

		HomePage hp = new HomePage(driver);
		hp.getContactslnk().click();

		// step3:click on "create Contact" Button
		ContactsPage cp = new ContactsPage(driver);
		cp.getCreateNewcontactBtn().click();

		// enter details
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		// date object for start date
		String startDate = jlib.getSystemDateYYYYDDMM();
		// date object for end date
		String endDate = jlib.getRequiredDateYYYYDDMM(30);

		cncp.createContact(lastName, startDate, endDate);
		cncp.saveContact();

		ContactInfo_page cip = new ContactInfo_page(driver);
		String actStartDate = cip.getStartDateInfo().getText();
		if (actStartDate.equals(startDate)) {
			System.out.println(startDate + "information is verified ==PASS");
		} else {
			System.out.println(startDate + "information is not verified == FAIL");
		}
		// verify
		String actEndDate = cip.getEndDateInfo().getText();
		if (actEndDate.equals(endDate)) {
			System.out.println(endDate + "information is verified ==PASS");
		} else {
			System.out.println(endDate + "information is not verified == FAIL");
		}
	}

}
