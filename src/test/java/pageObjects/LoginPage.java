package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	
	By txtEmailPath = By.id("input-email");
	By txtPassPath = By.id("input-password");
	By LoginButton = By.xpath("//input[@value=\"Login\"]");
	
	public void enterEmailAddress(String email) {
		driver.findElement(txtEmailPath).sendKeys(email);
	}
	
	public void enterPassword(String pass) {
		driver.findElement(txtPassPath).sendKeys(pass);
	}
	
	public void clickLoginButton() {
		driver.findElement(LoginButton).click();
	}

}
