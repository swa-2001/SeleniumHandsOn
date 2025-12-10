package Project.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//PAGE OBJECT FOR CHECKOUT PAGE
public class CheckOutPage {
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="first-name")
	WebElement first_name;
	
	@FindBy(id="last-name")
	WebElement last_name;
	
	@FindBy(id="postal-code")
	WebElement postal_code;
	
	@FindBy(id="continue")
	WebElement continue_button;
	
	public void check_out_info(String first,String last,String postal) {
		first_name.sendKeys(first);
		last_name.sendKeys(last);
		postal_code.sendKeys(postal);
		
	}
	public CheckoutOverview click_continue() {
		continue_button.click();
		return new CheckoutOverview(driver);
	}
	

}
