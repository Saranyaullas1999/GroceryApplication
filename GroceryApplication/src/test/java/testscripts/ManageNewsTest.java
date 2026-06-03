package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.GroceryBase;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends GroceryBase {
	
	HomePage homepage;
	ManageNewsPage managenews;
	
	@Test(description ="user is trying to add new news")
	public void verifyWhetherUserIsAbleToAddNewNews() throws IOException {
		
		String usernamevalue = ExcelUtility.readStringData(0, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		homepage = loginpage.clickSigninButton();
		
		managenews = homepage.clickOnManageNewsMoreInfoButton();
		
		String enternewnews = ExcelUtility.readStringData(0, 0, "ManageNews");
		managenews.clickOnNewButton().enterNews(enternewnews).clickOnSaveButton();
		boolean newsalertmessagedisplayed = managenews.getAlertAfterClickingSaveButton();
		Assert.assertTrue(newsalertmessagedisplayed,Constant.ADDNEWSERROR);
	}
	
	@Test(description= "user is try to search newly added news")
	public void verifyWhetherUserIsAbleToSearchNewlyAddedNews() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		homepage = loginpage.clickSigninButton();
		
		managenews = homepage.clickOnManageNewsMoreInfoButton();
		
		String searchednews = ExcelUtility.readStringData(0, 0, "ManageNews");
		managenews.clickOnSearchButton().enterNewlyAddedNewsForSearch(searchednews).clickSearchingButtonForNews();
		String actualnews = managenews.isSerachedNewsDisplayed();
		Assert.assertEquals(actualnews, searchednews,Constant.SEARCHNEWSERROR);
	}

}
