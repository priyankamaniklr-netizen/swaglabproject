package testpackage;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import basepackage.Baseclass;
import pagepackage.Homepage;

public class Hometest extends Baseclass{
	@Test(priority = 3)
	public void titlevalid() throws Exception {
		test=extent.createTest("titlevalid");


		String exptitle = "Swag Labs";
		String acttitle = homeobj.titlemetod();
		Assert.assertEquals(exptitle, acttitle);
		System.out.println(acttitle);
	}

	@Test(priority = 4)
	public void logvalidmthd() throws Exception {
		test=extent.createTest("logvalidmthd");

		Boolean value = homeobj.logoverify();
		System.out.println(value);
		Assert.assertTrue(value);

		Thread.sleep(2000);
	}
	@Test(priority = 5)
	public void tesxvalid()  {
		test=extent.createTest("tesxvalid");

		homeobj.textverification();
		System.out.println("textprsent");
		
	}
	@Test(priority = 6)
	public void namemethd()  {
		test=extent.createTest("namemethd");

		homeobj.namemethd();
		System.out.println("dropdown sessfully");
		
	}
	@Test(priority = 7)
	public void addmethd() throws InterruptedException  {
		test=extent.createTest("addmethd");

		homeobj.addmethd();
		System.out.println("Add  suces");
		Thread.sleep(2000);
		
		
	}
		


	@AfterTest
	public void teardown() {
		driver.quit();
	}
}
		
		

