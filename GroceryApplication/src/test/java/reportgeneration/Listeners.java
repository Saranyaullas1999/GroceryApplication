package reportgeneration;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utilities.ExtentReportUtility;

public class Listeners implements ITestListener {
	
	ExtentTest test;
	ExtentReports extent = ExtentReportUtility.createExtentReports();//extentreportutility class configure in listeners class
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); 
	
	// All methods are predefined.These methods are in the ITestListener interface
	
	public void onTestStart(ITestResult result) { // after clicking the run button , this method execute before the test case execution
		//which test case is going to execute and this fetch the methodname of that testcase
		
		ITestListener.super.onTestStart(result);
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
		
	}
	
	public void onTestSuccess(ITestResult result) { // if the test case is passed,it automatically execute this method
		
		ITestListener.super.onTestSuccess(result);
		extentTest.get().log(Status.PASS, "Test Passed"); //status and description
		
	}
	
	public void onTestFailure(ITestResult result) { // if the test case is failed,it automatically execute this method
		
		ITestListener.super.onTestFailure(result);
		
		extentTest.get().log(Status.FAIL, "Test Failed"); //status and description
		extentTest.get().fail(result.getThrowable());
		
		WebDriver driver = null;
		
		String testMethodName = result.getMethod().getMethodName();
		
		try {
			
		driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
				.get(result.getInstance());
		} catch (IllegalArgumentException e) {
		
		e.printStackTrace(); // exception or error print/log in the report 
		} catch (IllegalAccessException e) {
			
		e.printStackTrace();	
		} catch (NoSuchFieldException e) {
			
		e.printStackTrace();
		} catch (SecurityException e) {
			
		e.printStackTrace();
		}
		
		try {
		driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
		.get(result.getInstance());
		} catch(Exception e) {
		}
		}
	
		public void onTestSkipped(ITestResult result) { // in case a test case is skipped (because of network issue or url launch issues),automatically invoke the method
			
		ITestListener.super.onTestSkipped(result);
		extentTest.get().log(Status.SKIP, "Test Skipped");
		String testMethodName = result.getMethod().getMethodName();
		
		}
		
		public void onTestFailedButWithinSuccessPercentage(ITestResult result) {  // some test case we set success percentage, before success percentage sometimes the test case is failed
			
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
		}
		
		public void onTestFailedWithTimeout(ITestResult result) { // failed due to timeout
			
		ITestListener.super.onTestFailedWithTimeout(result);
		}
		
		public void onStart(ITestContext context) { // before on test start method , this method execute first
		
		ITestListener.super.onStart(context);
		}
		
		public void onFinish(ITestContext context) { // after all method execute
			 
		ITestListener.super.onFinish(context);
		extent.flush(); // to log the report details correctly
		}
		
	

}
