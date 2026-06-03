package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {
	public static int EXPLICITWAIT = 5;
	
	public void waitUntilElementToBeClickable(WebDriver driver, WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
		
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
    public void waitUntilAlertIsPresent(WebDriver driver, WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
		
		wait.until(ExpectedConditions.alertIsPresent());
	}
    
    public void waitUntilDomAttributeToBe(WebDriver driver, WebElement element) {
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
    	
    	wait.until(ExpectedConditions.domAttributeToBe(element, null, null));
    }
    
    public void waitUntilDomPropertyToBe(WebDriver driver, WebElement element) {
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
    	
    	wait.until(ExpectedConditions.domPropertyToBe(element, null, null));
    }
    
    
    


}
