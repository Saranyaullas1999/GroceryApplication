package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LoginPage {
	
	public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	WaitUtility wait = new WaitUtility();
	
	@FindBy (name="username") WebElement usernames;
	@FindBy (name="password") WebElement password;
	@FindBy (tagName="button") WebElement signin_button;
	@FindBy (xpath = "//p[text()='Dashboard']") WebElement dashboardDisplayed;
	@FindBy (xpath = "//b[text()='7rmart supermarket']") WebElement headingTextLoginPage;
	
	public LoginPage enterUsername(String usernamevalue) {//channing applied here
		usernames.sendKeys(usernamevalue);
		return this;//in the same page
	}
	
	public LoginPage enterPassword(String passwordvalue) {
		password.sendKeys(passwordvalue);
		return this;
	}
	
	public HomePage clickSigninButton() {
		wait.waitUntilElementToBeClickable(driver, signin_button);
		signin_button.click();
		return new HomePage(driver);
	}
	
	public boolean isDashboardDisplayed() {
		return dashboardDisplayed.isDisplayed();
	}
	public String getHeadingTextLoginPage() { //
		return headingTextLoginPage.getText();
	}

}
