package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
	
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException {// failed test case stored in the failedTestCase variable
		
		TakesScreenshot scrShot = (TakesScreenshot) driver; // takescreenshot interface is used to capture the screenshot
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE);// to store the screenshot as temporary
		
		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date());//when we call SimpleDateFormat class we get current date and time,so that store in the timestamp variable 
		
		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");//system is a class and getproperty is the method inside that class,here the user.dir calls it fetch the local path and create the folder outputscreenshot
		if(!f1.exists()) {
			f1.mkdirs();
		}
		
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + timeStamp + ".png";

		File finalDestination = new File(destination); // create a new file,the temporary file screenshot copy the file to finaldestination
		FileHandler.copy(screenShot, finalDestination);
		
	}

}
