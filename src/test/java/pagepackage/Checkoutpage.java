package pagepackage;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage {
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"first-name\"]")
	WebElement fristname;
	@FindBy(xpath = "//*[@id=\"last-name\"]")
	WebElement lastname;
	@FindBy(xpath = "//*[@id=\"postal-code\"]")
	WebElement postal;
	@FindBy(xpath = "//*[@id=\"continue\"]")
	WebElement continuebtn;
	@FindBy(xpath = "//*[@id=\"finish\"]")
	WebElement finish;

	public boolean checkoutvalidation() {
		String exptext = "Chekout: Your Information";
		boolean actual = driver.getPageSource().contains(exptext);
		return actual;
	}

	public void setvalue() {
		fristname.sendKeys("priya");
		lastname.sendKeys("m");
		postal.sendKeys("685612");
		continuebtn.click();
	}

	public boolean chekoutvalidation() {
		String exptext = "Chekout: Overview";
		boolean actual = driver.getPageSource().contains(exptext);
		return actual;

	}

	public void clickbtn() {
		finish.click();
	}

	public void screenshotmethod() throws Exception {
		Thread.sleep(3000);
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("./screenshot/swagcheck.png"));
		Thread.sleep(3000);

	}

	public Checkoutpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
