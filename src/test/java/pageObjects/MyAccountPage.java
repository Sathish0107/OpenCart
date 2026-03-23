package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);

	}

	By myAccountHeader = By.xpath("//h2[text()='My Account']");
	By logOutButton = By.xpath("(//a[text()='Logout'])[2]");

	public boolean isAccountPageDisplayed() {

		try {
			return driver.findElement(myAccountHeader).isDisplayed();
		}

		catch (Exception e) {
			return false;
		}
	}

	public void clickLogout() {
		driver.findElement(logOutButton).click();
	}

}
