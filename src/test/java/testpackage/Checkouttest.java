package testpackage;

import org.testng.annotations.Test;

import basepackage.Baseclass;

public class Checkouttest extends Baseclass  {
	@Test(priority =12)
	public void checkoutmthd() throws Exception {
		test=extent.createTest("checkoutmthd");

		checkobj.checkoutvalidation();
		System.out.println("Text is present");
	}
	@Test(priority =13)
	public void setvalidation() throws Exception{
		test=extent.createTest("setvalidation");

		checkobj.setvalue();
		System.out.println("Values passed successfully");

}
	@Test(priority =14)
	public void clickmthd() throws Exception{
		test=extent.createTest("clickmthd");

		checkobj.clickbtn();
		System.out.println("Finish clicked successfully");
}
	@Test(priority =15)
	public void screenmthd() throws Exception{
		test=extent.createTest("screenmthd");

		checkobj.screenshotmethod();
		System.out.println("Screenshot saved successfully");
}
	
}

