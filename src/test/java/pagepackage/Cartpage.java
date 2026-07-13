package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"continue-shopping\"]")
	WebElement shopping;
	@FindBy(xpath = "//*[@id=\"remove-sauce-labs-onesie\"]")
	WebElement remove;
	@FindBy(xpath = "//*[@id=\"checkout\"]")
	WebElement checkout;

	public boolean cartvalidation() {
		String exptext = "Your Cart";
		boolean actual = driver.getPageSource().contains(exptext);
		return actual;
	}

	public String continuemethod() {
		String res = String.valueOf(shopping.isEnabled());
		return res;
	}

	public String removemethod() {

		String res1 = String.valueOf(remove.isEnabled());
		return res1;
	}

	public void checkoutmethod() {
		checkout.click();
	}

	public Cartpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
