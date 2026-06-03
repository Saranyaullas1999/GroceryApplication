
package mainproject;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ScreenshotUtility;

public class GroceryBase {
	Properties properties ; // properties is a predefined class
	FileInputStream file;
	
	
	public WebDriver driver;
	
	@BeforeMethod(alwaysRun = true)
	@Parameters("browsers")
	public void initializeBrowser(String browsers) throws IOException {
		properties = new Properties();
		file = new FileInputStream(Constant.CONFIGFILE);// add the path of the config file inside the constant class
		properties.load(file); // to load the file
		if(browsers.equalsIgnoreCase("chrome")) { //this method is used to ignore case sensitivity issue
			driver = new ChromeDriver();
		}
		else if(browsers.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browsers.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver();
			driver = new EdgeDriver();
		}
		
		//driver.get("https://groceryapp.uniqassosiates.com/admin/login");
		driver.get(properties.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//duration is predefined class(implicit wait)
	}
	
	@AfterMethod(alwaysRun = true )
	public void driverQuit(ITestResult iTestResult) throws IOException {//ITestResult is a predefined interface(maintain the testcase lifecycle)
		if(iTestResult.getStatus() == ITestResult.FAILURE) {
			ScreenshotUtility screenShot = new ScreenshotUtility();
			screenShot.getScreenshot(driver, iTestResult.getName());
		}
		//driver.quit();
	}

}
