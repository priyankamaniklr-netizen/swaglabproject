package basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepackage.Cartpage;
import pagepackage.Checkoutpage;
import pagepackage.Homepage;
import pagepackage.Loginpage;

public class Baseclass {
public static WebDriver driver;
public Loginpage loginobj;
public Homepage homeobj;
public Cartpage cartobj;
public Checkoutpage checkobj;
public static ExtentSparkReporter reporter;
public static ExtentReports extent;
public static ExtentTest test;
	
	@BeforeTest
	public void browsersetup() {
		reporter = new ExtentSparkReporter("./report/myreport2.html");
		reporter.config().setDocumentTitle("Automationreport");
		reporter.config().setReportName("functional test");
		reporter.config().setTheme(Theme.DARK);

		extent = new ExtentReports();
		extent.attachReporter(reporter);

		extent.setSystemInfo("Hostname", "localhost");
		extent.setSystemInfo("OS", "windows9");
		extent.setSystemInfo("Tester Name", "priya");
		extent.setSystemInfo("Browser Name", "chrome");
		ChromeOptions options =  new ChromeOptions();
		options.addArguments("--incognito");
		
		driver=new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();


}
	
	@BeforeMethod
	public void objectmethd() {
	 loginobj = new Loginpage(driver);
	 homeobj = new Homepage(driver);
	 cartobj = new Cartpage(driver);
	 checkobj = new Checkoutpage(driver);
	  
	
	
}
	@AfterMethod
	public void aftermthd(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {

			test.log(Status.FAIL, "test case failed is " + result.getName());
			test.log(Status.FAIL, "test case failed is " + result.getThrowable());
		} else if (result.getStatus() == ITestResult.SUCCESS) {

			test.pass("Test Passed: " + result.getName());

		}

		else if (result.getStatus() == ITestResult.SKIP) {

			test.skip("Test Skipped: " + result.getName());
		}

	}

	@AfterTest
	public void teardown() {
		extent.flush();
		driver.quit();
}
}
