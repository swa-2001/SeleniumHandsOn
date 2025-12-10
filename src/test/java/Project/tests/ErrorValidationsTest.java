package Project.tests;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Project.TestComponents.BaseTest;
import Project.TestComponents.Retry;
import Project.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {
	
	@Test(dataProvider="getData", groups= {"runonlythis"})
	public void correctPasswordUsername(String user) {
		
		page.login_app(user,"secret_sauce");
		
		WebElement name = page.getAppName();
		Assert.assertTrue(name.isDisplayed());
	}

	@Test(retryAnalyzer=Retry.class)
	public void WrongPassword() {
		page.login_app("standard_user","ss");
		Assert.assertEquals(page.getErrorMessage(),"Epic sadface: Username and password do not match any user");
	}
	
	@Test
	public void WrongUsername() {
		page.login_app("stan","secret_sauce");
		Assert.assertEquals(page.getErrorMessage(),"Epic sadface: Username and password do not match any user in this service");
	}
	
	@Test
	public void lockedOutUser() {
		page.login_app("locked_out_user","secret_sauce");
		Assert.assertEquals(page.getErrorMessage(),"Epic sadface: Sorry, this user has been locked out.");
	}
	
	@DataProvider
	public Object[] getData(){             //Object is generic datatype , can accept any type of data (int,string etc)
		Object[] obj = new Object[5];
		obj[0]="standard_user";
		obj[1]="problem_user";		
		obj[2]="performance_glitch_user";
		obj[3]="error_user";
		obj[4]="visual_user";
		
		return obj;
	}
}
