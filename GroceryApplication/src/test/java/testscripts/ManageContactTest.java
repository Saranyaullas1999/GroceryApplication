package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainproject.GroceryBase;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageContactPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;

public class ManageContactTest extends GroceryBase{
	HomePage homepage;
	ManageContactPage managecontact;
	
	@Test(description = "user is trying to update the contact details")
	public void verifyUserIsAbleToUpdateContactDetails() throws IOException {
		
		String usernamevalue = ExcelUtility.readStringData(0, 0,"LoginPage" );
		String passwordvalue = ExcelUtility.readStringData(0, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(usernamevalue).enterPassword(passwordvalue);
		homepage = loginpage.clickSigninButton();
		
		managecontact = homepage.clickonManageContactMoreInfoButton();
		
		RandomDataUtility randomdata = new RandomDataUtility();
		String number = randomdata.randomMobileNumber();
		String address = ExcelUtility.readStringData(0, 0, "ContactAddress");
		managecontact.clickContactEditButton().editPhoneNumberInContacts(number).editAddressInContacts(address).clickOnUpdateButton();
		boolean contactalertDisplayed = managecontact.getAlertAfterClickingUpdateButton();
		Assert.assertTrue(contactalertDisplayed,Constant.UPDATECONTACTERROR);
	}

}
