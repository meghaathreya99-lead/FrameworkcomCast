package practice.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.BaseTest.BaseClass;

public class PracticeBc_Lis_Test extends BaseClass{

	@Test
	public void sampletest1() {
		System.out.println("Start1");
	}
	@Test
	public void sampletest2() {
		System.out.println("Start2");	
	}
	@Test
	public void sampletest3() {
		System.out.println("Start3");
		String actTitle =driver.getTitle();
		Assert.assertEquals(actTitle, "Login");
		System.out.println("Step-1");
		System.out.println("Start3");	
	}
	@Test
	public void sampletest4() {
		System.out.println("Start4");
	}
	@Test
	public void sampletest5() {
		System.out.println("Start5");
	}
	
}
