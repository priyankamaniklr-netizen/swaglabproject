package testpackage;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import basepackage.Baseclass;
import pagepackage.Loginpage;

public class Logintest extends Baseclass {
	@Test(priority=1)
	public void logvalid() {
		test=extent.createTest("logvalid");

		
		loginobj.setvalues("standard_user","secret_sauce");
		loginobj.loginmethd();
	}
	
	@Test(priority=2)
	public void loginmthd() {
		test=extent.createTest("loginmthd");

		
		String acturl = loginobj.loginvalidation();
		System.out.println("Actual url is : " + acturl);
		String expturl = "https://www.saucedemo.com/inventory.html";
		Assert.assertEquals(acturl, expturl);
	}
	
	@AfterTest
	public void teardown() {
		driver.quit();

}
}



