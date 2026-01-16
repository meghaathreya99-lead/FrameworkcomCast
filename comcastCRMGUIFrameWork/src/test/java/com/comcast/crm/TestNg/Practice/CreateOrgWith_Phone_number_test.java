package com.comcast.crm.TestNg.Practice;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.BaseTest.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewOrganizationPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationsPage;

public class CreateOrgWith_Phone_number_test extends BaseClass {
	@Test
	public void createOrgWithPhonenumberTest() throws Throwable {
				// read test script data from excel file

		String orgName = elib.getDataFromExcel("org", 7, 2) + jlib.getRandomNumber();
		String phoneNumber = elib.getDataFromExcel("org", 7, 3);
		
		// step2:navigate organization module
	    HomePage hp = new HomePage(driver);
		hp.getOrglnk().click();

		// step3:click on "create organization" Button
		
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName, "mallesh", phoneNumber);
	

		// verify the industries and type info
		String actPhonenumber = driver.findElement(By.id("dtlview_Phone")).getText();
		if (actPhonenumber.equals(phoneNumber)) {
			System.out.println(phoneNumber + "information is verified ==PASS");
		} else {
			System.out.println(phoneNumber + "information is not verified == FAIL");
		}
		
	}
}
