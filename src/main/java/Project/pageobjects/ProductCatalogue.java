package Project.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Project.AbstractComponents.AbstractComponent;

//PAGE OBJECT FOR PRODUCT CATALOGUE PAGE
public class ProductCatalogue extends AbstractComponent {
	
	WebDriver driver;
	public ProductCatalogue(WebDriver driver){
		super(driver);                                             
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement> products = driver.findElements(By.className("inventory_item"));
	
	
	@FindBy(className="inventory_item")
	List<WebElement> products;
	
	@FindBy(className="shopping_cart_link")
	WebElement cartButton;
	
	By addToCartButton = By.cssSelector(".inventory_item_description .pricebar .btn_inventory");
	By productName = By.cssSelector(".inventory_item_description .inventory_item_label .inventory_item_name");
	
	public List<WebElement> listOfProducts() {
		return products;
	}
	public void click_button(WebElement button ) {
		button.click();
	}
	
	public void add_desired_product_to_cart(String prod_name) {
		List<WebElement> products = listOfProducts();
		WebElement ele = products.stream()             //WebElement for name of product
		.filter(w->w.findElement(productName)
				.getText().equals(prod_name))
		.findFirst().orElse(null);
		
		
		
		ele.findElement(addToCartButton).click();
		
	}
	
	
}
