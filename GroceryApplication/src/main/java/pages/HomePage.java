package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy (xpath = "//img[@class='img-circle']") WebElement adminbutton;
	@FindBy (xpath = "//i[@class='ace-icon fa fa-power-off']") WebElement logoutbutton;
	@FindBy (xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']") WebElement admin_users_infobutton;
	@FindBy (xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-contact' and @class='small-box-footer']") WebElement managecontact_infobutton;
	@FindBy (xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']") WebElement managenews_infobutton;
	
	public HomePage clickAdminbutton() {
		adminbutton.click();
		return this;
	}
	public LoginPage clickLogoutbutton() {
		logoutbutton.click();
		return new LoginPage(driver);
	}
	
	public AdminUsersPage clickOnAdminUsersMoreInfoButton() {
		admin_users_infobutton.click();
		return new AdminUsersPage(driver);
	}
	
	public ManageContactPage clickonManageContactMoreInfoButton() {
		managecontact_infobutton.click();
		return new ManageContactPage(driver);
	}
	
	public ManageNewsPage clickOnManageNewsMoreInfoButton() {
		managenews_infobutton.click();
		return new ManageNewsPage(driver);
	}

}
