package testscripts;

import org.testng.annotations.Test;

import constant.Constant;

import java.io.IOException;



import mainproject.GroceryBase;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;


import org.testng.Assert;

public class HomeTest extends GroceryBase{
	HomePage homepage;
	
	@Test(description = "user is trying to logout from the home page")
	public void verifyUserIsAbleToSuccessfullyLogout() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		homepage = loginpage.clickSigninButton();
		homepage.clickAdminbutton();
		loginpage = homepage.clickLogoutbutton();
		String expected = "7rmart supermarket";
		String actual = loginpage.getHeadingTextLoginPage();
		Assert.assertEquals(actual, expected,Constant.LOGOUTERROR);
		
	}

}
