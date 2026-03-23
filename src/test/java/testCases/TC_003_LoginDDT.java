package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_003_LoginDDT extends BaseClass {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "Datadriven")
	public void verify_loginDDT(String email, String password, String res) {

		logger.trace("********** Starting TC_003_LoginDDT **********");
		logger.debug("This is debug log message");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			logger.info("Clicked the my account button");
			hp.clickLoginButton();
			logger.info("Clicked the login button");
			LoginPage lp = new LoginPage(driver);
			logger.info("providing the login details");
			lp.enterEmailAddress(email);
			lp.enterPassword(password);
			lp.clickLoginButton();
			logger.info("Clicked the login button");
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isAccountPageDisplayed();
			if (res.equalsIgnoreCase("Valid")) {
				if (targetPage == true) {
					macc.clickLogout();
					Assert.assertTrue(true);
				} else {
					Assert.assertTrue(false);
				}
			}

			if (res.equalsIgnoreCase("Invalid")) {
				if (targetPage == true) {
					macc.clickLogout();
					Assert.assertTrue(false);
				}

				else {
					Assert.assertTrue(true);
				}
			}

		} catch (Exception e) {
			Assert.fail("Exception occured " + e.getMessage());
		} finally {
			logger.info("****Finished TC_003 test case execution*****");
		}

	}

}
