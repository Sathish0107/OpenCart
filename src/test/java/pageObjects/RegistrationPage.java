package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);

	}

	By txtFirstName = By.id("input-firstname");
	By txtLastName = By.id("input-lastname");
	By txtEmail = By.id("input-email");
	By txtPassword = By.id("input-password");
	By txtCfmPassword = By.id("input-confirm");
	By txtTelePhone = By.id("input-telephone");
	By agreeButton = By.name("agree");
	By continueButton = By.xpath("//input[@type=\"submit\"]");
	By confirmationMsg = By.xpath("//h1[text()='Your Account Has Been Created!']");

	public void enterFirstName(String firstName) {
		driver.findElement(txtFirstName).sendKeys(firstName);

	}

	public void enterLastName(String lastName) {
		driver.findElement(txtLastName).sendKeys(lastName);

	}

	public void enterEmail(String email) {
		driver.findElement(txtEmail).sendKeys(email);

	}
	
	public void enterTelePhone(String phone) {
		driver.findElement(txtTelePhone).sendKeys(phone);

	}

	public void enterPassword(String password) {
		driver.findElement(txtPassword).sendKeys(password);

	}
	
	public void enterConfirmPassword(String password) {
		driver.findElement(txtCfmPassword).sendKeys(password);

	}

	public void clickAgreeButton() {
		driver.findElement(agreeButton).click();
	}

	public void clickContinueButton() {
		driver.findElement(continueButton).click();
	}

	public String getConfirmationMessage() {
		try {
			return driver.findElement(confirmationMsg).getText();
		} catch (Exception e) {
			return e.getMessage();
		}

	}
}
