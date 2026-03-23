package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass {

	@Test(groups = {"Regression", "Master"})
	public void verify_account_registration() {

		logger.info("********** Starting TC_001_AccountRegistrationTest **********");
		logger.debug("This is debug log message");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			logger.info("Clicked the my account button");
			hp.clickRegisterButton();
			logger.info("Clicked the register button");
			RegistrationPage rp = new RegistrationPage(driver);
			logger.info("providing the customer details");
			rp.enterFirstName(randomString().toLowerCase());
			rp.enterLastName(randomString().toLowerCase());
			rp.enterEmail(randomString().toLowerCase() + "@gmail.com");
			rp.enterTelePhone(randomNumeric());
			String password = randomAlphaNumeic();
			rp.enterPassword(password.toLowerCase());
			rp.enterConfirmPassword(password.toLowerCase());
			logger.info("provided the customer details");
			rp.clickAgreeButton();
			logger.info("Clicked the agree button");
			rp.clickContinueButton();
			logger.info("Clicked the continue button");
			logger.info("Validating the confirmation message");
			String confirmationMessage = rp.getConfirmationMessage();
			Assert.assertEquals(confirmationMessage, "Your Account Has Been Created!");
			logger.info("****TC001 Passed****");

		} catch (Throwable e) {
			logger.error("Test failed", e);
			Assert.fail(e.getMessage());
		} finally {
			logger.info("****Finished TC_001 test case execution*****");
		}

	}

}
