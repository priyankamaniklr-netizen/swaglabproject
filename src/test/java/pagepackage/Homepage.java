package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Homepage {
WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]")WebElement logo;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")WebElement name;
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-onesie\"]")WebElement add;
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")WebElement ican;




	
	public String titlemetod() {
		String title=driver.getTitle();
		return title;
		
	 
	}
	
	public Boolean logoverify() {
		Boolean res=logo.isDisplayed();
		return res;
			
		
	}
	public boolean textverification() 
	{
		String exptext = "Products";
	    boolean actual = driver.getPageSource().contains(exptext);
	    return actual;
	} 
	public void namemethd() {
		Select s = new Select(name);
   	    s.selectByVisibleText("Price (low to high)");
	}
	public void addmethd() {
		add.click();
		ican.click();
	
	}

   	    
   	    
	
	public Homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);

}
}
