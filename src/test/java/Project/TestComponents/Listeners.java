package Project.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Project.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {
	
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest=new ThreadLocal<>();;

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();  //IMPORTANT FOR REPORT GENERATION
		
	}

	@Override
	public void onStart(ITestContext context) {
		
		//test = extent.createTest(context.getName());
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		
		extentTest.get().fail(result.getThrowable());  //getThrowable() returns the test failure message
		//take screenshot, attach to report
		try {
		driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		}catch(Exception e) {
			e.printStackTrace();
		}
		//Here .get(result.getInstance()) returns an Object , So, does that mean Object is the super class for WebDriver?
		//Indirectly yes. So, Object is the super class for any class in java. When we create a class in java, it 
		//Implicitly imports Object class. But, WebDriver is an interface and interfaces in java cannot extend classes.
		// But , the classes which implement WebDriver interface , implicitly extend Object class. So, we can accept an
		// Object here in driver because driver is actually an object of the ChromeDriver class , only its type is the 
		//interface WebDriver.
		
		String path = null;
		try {
			path = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(path, result.getMethod().getMethodName());
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		
	}

	@Override
	public void onTestStart(ITestResult result) {
		
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
//		test.log(Status.PASS, "Test Passed Great!");
		extentTest.get().log(Status.PASS, "Test Passed Great!");
	}
	
	

}
