package pages;

//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class ManageContactPage {
	
	public WebDriver driver;
	
	public ManageContactPage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	PageUtility page = new PageUtility();
	
	@FindBy (xpath = "//a[@role='button']") WebElement contact_editbutton;
	@FindBy (id = "phone") WebElement changephonenumber;
	@FindBy (id = "content") WebElement changeaddress;
	@FindBy (name = "Update") WebElement updatebutton;
	@FindBy (xpath = "//div[@class='alert alert-success alert-dismissible']") WebElement getAlertMessage;
	
	
	public ManageContactPage clickContactEditButton() {
		contact_editbutton.click();
		return this;
	}
	
	public ManageContactPage editPhoneNumberInContacts(String phonenumber) {
		changephonenumber.clear();
		changephonenumber.sendKeys(phonenumber);
		return this;
	}
	
	public ManageContactPage editAddressInContacts(String address) {
		changeaddress.clear();
		changeaddress.sendKeys(address);
		return this;
	}
	
	public ManageContactPage clickOnUpdateButton() {
		page.selectClickByJavascript(driver, updatebutton);
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("arguments[0].click()", updatebutton);
		return this;
		
	}
	
	public boolean getAlertAfterClickingUpdateButton() {
		return getAlertMessage.isDisplayed();
	}

}
