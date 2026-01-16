package com.comcast.crm.TestNg.Practice;


import org.testng.annotations.Test;
import org.openqa.selenium.By;
import com.comcast.crm.BaseTest.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.ContactInfo_page;
import com.comcast.crm.ObjectRepositoryUtility.ContactsPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewContactPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewOrganizationPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationInformationPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationsPage;
import com.comcast.crm.ObjectRepositoryUtility.SelectOrg_in_Contact;

public class CreateContactWithOrg_testng_test extends BaseClass{
	@Test
	public void createContactWithOrgTest() throws Throwable {
	
			//read test script data from excel file
	 String lastName=elib.getDataFromExcel("contact", 7, 3) + jlib.getRandomNumber();
	 String orgName =elib.getDataFromExcel("contact", 7, 2) + jlib.getRandomNumber();
	
		 
		//lauching the browser
				//step1: login 
				//step2:navigate organization module
	 HomePage hp = new HomePage(driver);
	 hp.getOrglnk().click();
	   // driver.findElement(By.linkText("Organizations")).click();
	    
	    //step3:click on "create organization" Button
	 OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName, "malleshwaram");

			//verify Header msg
		OrganizationInformationPage oip = new OrganizationInformationPage(driver);
     	String actheaderorgName = oip.getHeaderMsg().getText();
     	if(actheaderorgName.contains(orgName)) {
        	System.out.println(orgName + "is created ==PASS");
        }
        else {
        	System.out.println(orgName + "is not created == FAIL");
}
        
        //step 5: navigate to contact module
     	hp.getContactslnk().click();

		ContactsPage cp = new ContactsPage(driver);
		cp.getCreateNewcontactBtn().click();
		
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createContactwithOrg(lastName);
	
	
		//switch to child window
		wlib.switchToTabOnUrl(driver, "module=Accounts");
	  
		//to search the orgname in search text
		SelectOrg_in_Contact selorg = new SelectOrg_in_Contact(driver);
		selorg.selectOrg(orgName);
		driver.findElement(By.xpath("//a[text() ='"+ orgName + "']")).click();
		//switch to Parent window	
		wlib.switchToTabOnUrl(driver, "Contacts&action");
		cncp.saveContact();	
       //verify Header msg Expected Result
			ContactInfo_page cip = new ContactInfo_page(driver);
			String headerinfo =cip.getHeaderMsg().getText();
	        if(headerinfo.contains(lastName)) {
	        	System.out.println(lastName + "is created ==PASS");
	        }
	        else {
	        	System.out.println(lastName + "is not created == FAIL");
	        }
	   // verify the Header Orgname info Expected result	
	 String  actorgName = cip.getOrgInfo().getText();
     if(actorgName.trim().equals(orgName)) {
  	   System.out.println(orgName + "is created ==PASS");
      }
      else {
      	System.out.println(orgName + "is not created == FAIL");
      }
       
	}
}
	

		