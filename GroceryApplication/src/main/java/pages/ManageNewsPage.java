package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	
	public WebDriver driver;
	
	public ManageNewsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@onclick='click_button(1)']") WebElement managenews_newbutton;
	@FindBy(id = "news") WebElement enternews;
	@FindBy(name = "create") WebElement savebutton;
	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']") WebElement alertmessage;
	@FindBy (xpath = "//a[@onclick='click_button(2)']") WebElement managenews_searchbutton;
	@FindBy(name = "un") WebElement searched_news_title;
	@FindBy(name = "Search") WebElement searchbutton;
	@FindBy(xpath = "//table//tbody//tr[1]//td[1]") WebElement searchednews;
	
	public ManageNewsPage clickOnNewButton() {
		managenews_newbutton.click();
		return this;
	}
	
	public ManageNewsPage enterNews(String enternewnews) {
		enternews.sendKeys(enternewnews);
		return this;
	}
	
	public ManageNewsPage clickOnSaveButton() {
		savebutton.click();
		return this;
	}
	
	public boolean getAlertAfterClickingSaveButton() {
		return alertmessage.isDisplayed();
	}
	
	public ManageNewsPage clickOnSearchButton() {
		managenews_searchbutton.click();
		return this;
	}
	
	public ManageNewsPage enterNewlyAddedNewsForSearch(String searchednews) {
		searched_news_title.sendKeys(searchednews);
		return this;
	}
	
	public ManageNewsPage clickSearchingButtonForNews() {
		searchbutton.click();
		return this;
	}
	
	public String isSerachedNewsDisplayed() {
		return searchednews.getText();
	}
	
}
