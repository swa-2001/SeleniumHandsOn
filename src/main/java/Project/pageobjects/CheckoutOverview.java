package Project.pageobjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverview {
	
	private By page_title = By.className("title");
	private By cart_item_name = By.cssSelector(".inventory_item_name");
	private By cart_item_price = By.cssSelector(".inventory_item_price");
	private By paymentId = By.cssSelector(".summary_info div:nth-child(2)");
	private By cart_items_list = By.cssSelector(".cart_item");
	private By cart_total_amount = By.cssSelector("summary_subtotal_label");
	private By tax_amount = By.cssSelector(".summary_tax_label");
	private By total_amount_to_be_paid = By.cssSelector("summary_total_label");
	private By finish_button = By.cssSelector("finish");
	
	
	WebDriver driver;
	public CheckoutOverview(WebDriver driver){
		this.driver = driver;
	}
	
	public String getTitle() {
		return driver.findElement(page_title).getText();
	}
	public String getPaymentInformation() {
		 return driver.findElement(cart_item_name).getText();
	}
	
	//RETURNS CART ITEM NAMES AS LIST
	public List<String> getCartItemList(){
		List<WebElement> s=driver.findElements(cart_item_name);
		return s.stream().map(w->w.getText()).collect(Collectors.toList());
		
	}
	
	//RETURNS LIST OF PRICE OF THE ITEMS
	public List<Double> cartItemPrice(){
		List<WebElement> cart_item_price_list = driver.findElements(cart_item_price);
		List<Double> priceList=cart_item_price_list.stream().map(w->{
			String[] arr=w.getText().split("\\$");
			double value=Double.parseDouble(arr[1]);
			return value;
		}).collect(Collectors.toList());
		
		return priceList;
		
	}
	
	//RETURNS CART TOTAL AMOUNT WITHOUT TAX
	public double cartTotalAmount() {
		return Double.parseDouble(driver.findElement(cart_total_amount).getText().split("\\$")[1]);
	}
	
	//RETURNS TAX AMOUNT
	public double taxAmount() {
		return Double.parseDouble(driver.findElement(tax_amount).getText().split("\\$")[1]);
	}
	
	//RETURNS CART TOTAL AMOUNT + TAX AMOUNT
	public double totalAmountToBePaid() {
		return Double.parseDouble(driver.findElement(total_amount_to_be_paid).getText().split("\\$")[1]);
	}
	
}
