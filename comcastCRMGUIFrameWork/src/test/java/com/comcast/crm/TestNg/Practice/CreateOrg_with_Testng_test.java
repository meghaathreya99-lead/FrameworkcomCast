package com.comcast.crm.TestNg.Practice;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.BaseTest.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.CreatingNewOrganizationPage;
import com.comcast.crm.ObjectRepositoryUtility.HomePage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationInformationPage;
import com.comcast.crm.ObjectRepositoryUtility.OrganizationsPage;


	public class CreateOrg_with_Testng_test extends BaseClass{
	
		@Test
		public void createOrgTest()  throws Throwable {
			
			//read test script data from excel file
			
			String orgName=elib.getDataFromExcel("org", 1, 2) + jlib.getRandomNumber();
	
			//step2:navigate organization module
		    driver.findElement(By.linkText("Organizations")).click();
		    
		    //step3:click on "create organization" Button
		    HomePage hp = new HomePage(driver);
			hp.getOrglnk().click();

			OrganizationsPage cnp = new OrganizationsPage(driver);
			cnp.getCreateNeworgBtn().click();
			
			CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
			cnop.createorg(orgName, "malleshwaram");
		
			          // verify  Header OrgName info Expected Result
			OrganizationInformationPage oip = new OrganizationInformationPage(driver);
	     	String actorgName = oip.getHeaderMsg().getText();
			if(actorgName.contains(orgName)) {
		    	   System.out.println(orgName + "is created == PASS");
		        }
		        else {
		        	System.out.println(orgName + "is not created == FAIL");
		        }
		       
		       }
		}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		/*
		 * @FindBy(name="user_name") WebElement ele1;
		 * 
		 * @FindBy(name="user_password") WebElement ele2;
		 * 
		 * @FindBy(id="submitButton") WebElement ele3;
		 * 
		 * }
		 */