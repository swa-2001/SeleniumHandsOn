package Project.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Project.pageobjects.LoginPage;

public class BaseTest {
	public WebDriver driver;
	public LoginPage page;
	
	

	public WebDriver initializeDriver() throws IOException {
		// properties class
		 Properties prop = new Properties();
		 FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\Project\\resources\\GlobalData.properties");
		 prop.load(fis);									//C:\Users\HP\git\repository\SeleniumFramework\src\main\java\Project\resources\GlobalData.properties
		 String browsername = prop.getProperty("browser");
		 if(browsername.equalsIgnoreCase("chrome")) {
			 driver = new ChromeDriver();
		 }
		 else if (browsername.equalsIgnoreCase("edge")) {
			 driver = new EdgeDriver();
			 
		 }
		 else if(browsername.equalsIgnoreCase("firefox")){    
			 driver = new FirefoxDriver();
		 }
	
		 driver.manage().window().maximize();
		 return driver;
	}
	
	public String getScreenshot(String testcasename, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+"\\reports\\"+testcasename+".png");
		FileUtils.copyFile(src, file);
		return System.getProperty("user.dir")+"\\reports\\"+testcasename+".png";
	}
	
	@BeforeMethod(alwaysRun=true)
	public LoginPage launchApp() throws IOException {
		driver = initializeDriver();
	    page = new LoginPage(driver);
		page.firstpage();
		return page;
	}
	
	
	@AfterMethod(alwaysRun=true)
	public void teardown() throws InterruptedException {
		Thread.sleep(300);
		driver.close();
	}
	
}
