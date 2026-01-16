package com.comcast.crm.TestNg.Practice;
	
import org.testng.annotations.Test;
import com.comcast.crm.BaseTest.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.ContactInfo_page;
import com.comcast.crm.ObjectRepositoryUtility.ContactsPage;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewContactPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;

	public class CreateContactWithSupportData_testng_test  extends BaseClass{
		@Test
		public void createcontactWithDatetest()throws Throwable {
		
		//read test script data from excel file
		 String lastName=elib.getDataFromExcel("contact", 4, 2) + jlib.getRandomNumber();
		 
		 HomePage hp = new HomePage(driver);
		 hp.getContactslnk().click();
		 
		// step3:click on "create Contact" Button
			ContactsPage cp = new ContactsPage(driver);
			cp.getCreateNewcontactBtn().click();

			// enter details
			CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
			 //date object for start date
			String startDate = jlib.getSystemDateYYYYDDMM();
			//date object for end date
		    String endDate = jlib.getRequiredDateYYYYDDMM(30);
			
		    cncp.createContact(lastName, startDate, endDate);
		    cncp.saveContact();
			
			 ContactInfo_page cip = new ContactInfo_page(driver);
			String actStartDate =cip.getStartDateInfo().getText();
	        if(actStartDate.equals(startDate)) {
	        	System.out.println(startDate  +  "information is verified ==PASS");
	        }
	        else {
	        	System.out.println(startDate   +  "information is not verified == FAIL");
	        }
	        //verify   
	        String actEndDate =cip.getEndDateInfo().getText();
	        if(actEndDate.equals(endDate)) {
	        	System.out.println(endDate  +  "information is verified ==PASS");
	        }
	        else {
	        	System.out.println(endDate   +  "information is not verified == FAIL");
	        }
	          

	}
	}

