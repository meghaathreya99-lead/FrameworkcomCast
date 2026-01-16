package com.comcast.crm.TestNg.Practice;
import org.testng.annotations.Test;

import com.comcast.crm.BaseTest.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewOrganizationPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;

import com.comcast.crm.ObjectRepositoryUtility.OrganizationInformationPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationsPage;
public class CreateOrgWithIndustries_test extends BaseClass{
	@Test
	public void createOrgWithIndusties() throws Throwable {
				// read test script data from excel file

		String orgName = elib.getDataFromExcel("org", 4, 2) + jlib.getRandomNumber();
		String indstries = elib.getDataFromExcel("org", 4, 3);
		
	    //navigate to org
	    HomePage hp = new HomePage(driver);
		hp.getOrglnk().click();
		
		//create org
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();
		
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName, indstries, "malleswaram");
		
		//verify industri info
		OrganizationInformationPage oip = new OrganizationInformationPage(driver);
     	String actindustries = oip.getIndustryinfo().getText();
     	if (actindustries.equals(indstries)) {
			System.out.println(indstries + "information is verified ==PASS");
		} else {
			System.out.println(indstries + "information is not verified == FAIL");
		}
     
	}
}
