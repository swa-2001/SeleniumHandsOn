package Project.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//PAGE OBJECT FOR LOGIN PAGE
public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="user-name")
	WebElement username;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement login;
	
	@FindBy(css="h3[data-test='error']")
	WebElement error;
	
	@FindBy(className="app_logo")
	WebElement appName;
	
	
	public ProductCatalogue login_app(String user,String pass) {
		username.sendKeys(user);
		password.sendKeys(pass);
		login.click();
		ProductCatalogue p = new ProductCatalogue(driver);
		return p;
	}
	public String getErrorMessage() {
		return error.getText();
	}
	
	public void firstpage() {
		driver.get("https://www.saucedemo.com/");
	}
	public WebElement getAppName() {
		return appName;
	}

}
