package testscripts;

import org.testng.annotations.Test;

import constant.Constant;

import java.io.IOException;


import org.testng.Assert;


import mainproject.GroceryBase;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;

public class AdminUsersTest extends GroceryBase {
	HomePage homepage;
	AdminUsersPage adminuserspage;
	@Test(description = "user is trying to add new user")
	public void verifyWhetherUserIsAbleToAddNewAdminUser() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		homepage = loginpage.clickSigninButton();
		
		adminuserspage = homepage.clickOnAdminUsersMoreInfoButton();
		
		RandomDataUtility randomdata = new RandomDataUtility();
		String adminusername = randomdata.randomUsername();
		String adminpassword = randomdata.randomPassword();
		adminuserspage.clcikNewButton().enterAdminUsername(adminusername).enterAdminPassword(adminpassword).selectUserType().clickSaveButton();
		boolean alertDisplayed = adminuserspage.getAlertAfterClickingSaveButton();
		Assert.assertTrue(alertDisplayed,Constant.NEWUSERADDERROR);
	
	}
	
	@Test(description ="user is trying to search the newly added user")
	public void verifyWhetherUserIsAbleToSearchTheNewelyAddedUser() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		homepage = loginpage.clickSigninButton();
		adminuserspage = homepage.clickOnAdminUsersMoreInfoButton();
		
		
		//RandomDataUtility randomdata = new RandomDataUtility();
		String adminusername = ExcelUtility.readStringData(0, 0, "AdminUsers");
		adminuserspage.clickSerachButton().searchAdminUsername(adminusername).selectSearchUserType().clickOnSearchButton();
		String actualusername = adminuserspage.isSerachedUserDisplayed();
		Assert.assertEquals(actualusername, adminusername,Constant.SEARCHUSERERROR);
	}

}
