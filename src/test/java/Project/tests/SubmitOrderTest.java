package Project.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Project.TestComponents.BaseTest;
import Project.pageobjects.CartPage;
import Project.pageobjects.CheckOutPage;
import Project.pageobjects.CheckoutOverview;
import Project.pageobjects.ProductCatalogue;

import org.openqa.selenium.support.ui.WebDriverWait;  
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {

	    @Test
		public void submitorder() throws IOException{
		
		String item="Sauce Labs Onesie";
		ProductCatalogue p = page.login_app("standard_user","secret_sauce");	
		List<WebElement> products = p.listOfProducts();
		System.out.println("List of products on screen"+products);
		p.add_desired_product_to_cart(item);
		CartPage cartpage = p.click_cart_button();
		Boolean val=cartpage.verifyCartProducts(item);
		Assert.assertTrue(val);
		CheckOutPage checkout = cartpage.click_checkout_button();
		checkout.check_out_info("Swathi", "lok", "123456");
		CheckoutOverview check_overview = checkout.click_continue();
		Assert.assertEquals(check_overview.getTitle(),"Checkout: Overview");
	}
	
	
//	@DataProvider
//	public Object[][] getData() {
		
//		HashMap<String,String> map=new HashMap<>();
//		map.put("username", "standard_user");
//		map.put("password", "secret_sauce");
//		map.put("item", "Sauce Labs Onesie");
//		
//		HashMap<String,String> map1=new HashMap<>();
//		map1.put("username", "performance_glitch_user");
//		map1.put("password", "secret_sauce");
//		map1.put("item", "Sauce Labs Bike Light");
		
//		Object[][] obj = new Object[1][1];
//		obj[0][0]="standard_user";
//		obj[0][1]=""
		
		
		
//		return new Object[][] {{map},{map1}};
		
	}

//}
  