package testpackage;

import org.testng.annotations.Test;

import basepackage.Baseclass;

public class Carttest extends Baseclass {
	@Test(priority=8)
	public void cartvalid() {
		test=extent.createTest("cartvalid");
		cartobj.cartvalidation();
		System.out.println("Text is present");
	}
	@Test(priority=9)
	public void continuvalid() {
		test=extent.createTest("continuvalid");

		cartobj.continuemethod();
		System.out.println("Continue shpping is enabled");
	

}
	@Test(priority=10)
	public void removevalid() {
		test=extent.createTest("removevalid");

		cartobj.removemethod();
		System.out.println("Remove is enabled");
	
	
}
	@Test(priority=11)
	public void checkoutvalid() throws Exception {
		test=extent.createTest("checkoutvalid");

		cartobj.checkoutmethod();
		System.out.println("Checkout clicked successfully");
		Thread.sleep(2000);
		
	
	}
}
