package testscripts;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constant.Constant;

import java.io.IOException;

import org.testng.Assert;


import mainproject.GroceryBase;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends GroceryBase {
	HomePage home;
	
	@Test(priority = 1, description = "user is trying to login with valid credntials",groups = {"smoke"})
	public void verifyUserLoginWithValidCredntials() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home = loginpage.clickSigninButton();
		boolean dashboardDisplayed = loginpage.isDashboardDisplayed();//value store in the dashboardDisplayed
		Assert.assertTrue(dashboardDisplayed, Constant.VAILDCREDENTIALERROR);
	}
	
	@Test(priority = 2, description = "user is trying to login with invalid credntials", retryAnalyzer = retry.Retry.class)
	public void verifyUserLoginWithInvalidCredential() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(1, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(1, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue).clickSigninButton();
		String expected = "7rmart supermarket";
		String actual = loginpage.getHeadingTextLoginPage();
		Assert.assertEquals(actual, expected, Constant.INVALIDCREDENTIALERROR);
	}
	
	@Test(priority = 3, description = "user is trying to login with invalid username")
	public void verifyUserLoginWithInvalidUsername() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(2, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(2, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue).clickSigninButton();
		String expected = "7rmart supermarket";
		String actual = loginpage.getHeadingTextLoginPage();
		Assert.assertEquals(actual, expected, Constant.INVALIDUSERNAMEERROR);
	}
	
	@Test(priority = 4, description = "user is trying to login with invalid password",groups = {"smoke"},dataProvider = "loginProvider")
	public void verifyUserLoginWithInvalidPassword(String usernamevalue, String passwordvalue) throws IOException {
		//String usernamevalue = ExcelUtility.readStringData(3, 0,"LoginPage" );
		//String passwordvalue = ExcelUtility.readStringData(3, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue).clickSigninButton();
		String expected = "7rmart supermarket";
		String actual = loginpage.getHeadingTextLoginPage();
		Assert.assertEquals(actual, expected, Constant.INVALIDPASSWORDERROR);
	}
	
	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException{ //
		
		return new Object[][] { new Object[] { "admin" , "admin22" }, new Object[] { "admin123" , "123" },
		// new Object[] {ExcelUtilty.getStringData(3,
		//0,"Login"),ExcelUility.getStringData(3,1,"Login")}
		};
	}
	

}
