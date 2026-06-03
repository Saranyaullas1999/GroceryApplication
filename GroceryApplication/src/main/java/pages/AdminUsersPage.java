package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.Select;

import utilities.PageUtility;

public class AdminUsersPage {
	public WebDriver driver;
	
	public AdminUsersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	PageUtility page = new PageUtility();
	
	@FindBy (xpath = "//a[@onclick='click_button(1)']") WebElement newbutton;
	@FindBy (id ="username") WebElement admin_username;
	@FindBy (id = "password") WebElement admin_password;
	@FindBy (id = "user_type") WebElement admin_usertype;
	@FindBy (name = "Create") WebElement save_button;
	@FindBy (xpath = "//a[@onclick='click_button(2)']") WebElement searchbutton;
	@FindBy (id = "un") WebElement search_username;
	@FindBy (id = "ut") WebElement select_usertype;
	@FindBy (name = "Search") WebElement search_button;
	@FindBy (xpath = "//div[@class='alert alert-success alert-dismissible']") WebElement getAlertmessage;
	@FindBy (xpath = "//table//tbody//tr[1]//td[1]") WebElement searcheduser;
	
	public AdminUsersPage clcikNewButton() {
		newbutton.click();
		return this;
	}
	public AdminUsersPage enterAdminUsername(String adminusername) {
		admin_username.sendKeys(adminusername);
		return this;
	}
	
	public AdminUsersPage enterAdminPassword(String adminpassword) {
		admin_password.sendKeys(adminpassword);
		return this;
	}
	
	public AdminUsersPage selectUserType() {
		page.selectDragDropWithValue(admin_usertype,"admin");
		//Select sc = new Select(admin_usertype);
		//sc.selectByValue("admin");
		return this;
	}
	public AdminUsersPage clickSaveButton() {
		save_button.click();
		return this;
	}
	
	public AdminUsersPage clickSerachButton() {
		searchbutton.click();
		return this;
	}
	
	public AdminUsersPage searchAdminUsername(String searchadminusername) {
		search_username.sendKeys(searchadminusername);
		return this;
	}
	
	public AdminUsersPage selectSearchUserType() {
		page.selectDragDropWithValue(select_usertype,"admin");//page utility applied
		//Select sc = new Select(select_usertype);
		//sc.selectByValue("admin");
		return this;
	}
	
	public AdminUsersPage clickOnSearchButton() {
		search_button.click();
		return this;
	}
	
	public boolean getAlertAfterClickingSaveButton() {
		return getAlertmessage.isDisplayed();
	}
	
	public String isSerachedUserDisplayed() {
		return searcheduser.getText();
	}

}
