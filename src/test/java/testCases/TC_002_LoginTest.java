package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass {

	@Test(groups = {"Sanity", "Master"})
	public void LoginTest() {
		logger.info("********** Starting TC_002_LoginTest **********");
		logger.debug("This is debug log message");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			logger.info("Clicked the my account button");
			hp.clickLoginButton();
			logger.info("Clicked the login button");
			LoginPage lp = new LoginPage(driver);
			logger.info("providing the login details");
			lp.enterEmailAddress(prop.getProperty("email"));
			lp.enterPassword(prop.getProperty("password"));
			lp.clickLoginButton();
			logger.info("Clicked the login button");
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isAccountPageDisplayed();
			Assert.assertEquals(targetPage,true, "Login Failed!");
			logger.info("****TC002 Passed****");

		} catch (Throwable e) {
			logger.error("Test failed", e);
			Assert.fail(e.getMessage());
		} finally {
			logger.info("****Finished TC_002 test case execution*****");
		}

	}

}
