package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"user-name\"]")
	WebElement username;
	@FindBy(xpath = "//*[@id=\"password\"]")
	WebElement password;
	@FindBy(xpath = "//*[@id=\"login-button\"]")
	WebElement loginbtn;

	public void setvalues(String us, String pwd) {
		username.sendKeys(us);
		password.sendKeys(pwd);
	}

	public void loginmethd()    {
		loginbtn.click();
		
	}
	public String loginvalidation() {
		
		String actur1=driver.getCurrentUrl();
		return actur1;
		
	}

	public Loginpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
