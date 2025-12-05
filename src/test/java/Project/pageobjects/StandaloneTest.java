package Project.pageobjects;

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
import org.openqa.selenium.support.ui.WebDriverWait;  
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandaloneTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();

		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);

		options.setExperimentalOption("prefs", prefs);

		// Disable various password/security popup features
		options.addArguments("--disable-save-password-bubble");
		options.addArguments("--disable-features=PasswordManagerEnabled");
		options.addArguments("--disable-features=PasswordLeakDetection");
		options.addArguments("--disable-features=SafetyCheck");
		options.addArguments("--disable-features=ChromeSafetyCheck");
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		
		String item="Sauce Labs Onesie";
		
		
		LoginPage page = new LoginPage(driver);
		page.firstpage();
		ProductCatalogue p = page.login_app("standard_user","secret_sauce");
		
		
				
		List<WebElement> products = p.listOfProducts();
		System.out.println("List of products on screen"+products);
		
	
		p.add_desired_product_to_cart(item);

		
		
		CartPage cartpage = p.click_cart_button();
		
		
		
		Boolean val=cartpage.verifyCartProducts(item);
		Assert.assertTrue(val);
		
		CheckOutPage checkout = cartpage.click_checkout_button();
		
		
		
		checkout.check_out_info("Swathi", "lok", "123456");
	}

}
