package practice.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.BaseTest.BaseClass;

//@Listeners(com.comcast.crm.ListenerUtility.ListImpClass.class)
public class InvoiceTest_Listener extends BaseClass{

	@Test
	public void createInvoiceTest() {
		System.out.println("execute createInvoiceTest ");
		String actTitle =driver.getTitle();
		Assert.assertEquals(actTitle, "Login");
		System.out.println("Step-1");
		System.out.println("Step-2");
		System.out.println("Step-3");
		System.out.println("Step-4");
	}   
	
	
	@Test
	public void createInvoiceContactTest() {
		System.out.println("execute createInvoiceContactTest");
		
		System.out.println("Step-1");
		System.out.println("Step-2");
		System.out.println("Step-3");
		System.out.println("Step-4");
	}
}
