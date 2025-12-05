package Project.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//PAGE OBJECT FOR CART ITEM LIST PAGE
public class CartPage {
	WebDriver driver;

	public CartPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="checkout")
	WebElement checkout_button;
	
	@FindBy(className="inventory_item_name")
	List<WebElement> cart_list;
	
	public CheckOutPage click_checkout_button() {
		checkout_button.click();
		CheckOutPage checkout = new CheckOutPage(driver);
		return checkout;
	}
	
	public List<WebElement> get_cart_list(){
		return cart_list;
	}
	
	public boolean verifyCartProducts(String productname) {
		Boolean match = cart_list.stream().anyMatch(e->e.getText().equals(productname));
		return match;
	}
}
