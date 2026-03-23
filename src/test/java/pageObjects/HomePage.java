package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	By myAccountButton = By.xpath("//span[text()='My Account']");
	By registerButton = By.xpath("//a[text()='Register']");
	By loginButton = By.xpath("//a[text()='Login']");

	public void clickMyAccount() {
		driver.findElement(myAccountButton).click();
	}

	public void clickRegisterButton() {
		driver.findElement(registerButton).click();
	}
	
	public void clickLoginButton() {
		driver.findElement(loginButton).click();
	}
}
