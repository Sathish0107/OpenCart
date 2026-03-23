package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;
import java.util.Date;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties prop;

	@BeforeClass(groups = { "Regression", "Sanity", "Master" })
	@Parameters({ "os", "browser" })
	public void setUp(String os, String br) throws IOException {

		logger = LogManager.getLogger(this.getClass()); // to get the classname
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		prop = new Properties();
		prop.load(file);

		/*
		 * if(prop.getProperty("execution_env").equalsIgnoreCase("remote")) {
		 * 
		 * //set platform name and browser ChromeOptions options = new ChromeOptions();
		 * 
		 * if(os.equalsIgnoreCase("windows")) { options.setPlatformName("Windows"); }
		 * else if(os.equalsIgnoreCase("Mac")) { options.setPlatformName("MAC"); } else
		 * { System.out.println("No matching os provided"); return; }
		 * 
		 * switch(browser.toLowerCase()) { case "chrome":
		 * options.setBrowserName("chrome"); break; case "edge" :
		 * options.setBrowserName("MicrosoftEdge"); break; default:
		 * System.out.println("No matching browser provided"); return; } driver = new
		 * RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap); }
		 */

		// ================= REMOTE =================
		// ================= REMOTE (Docker Grid) =================
				if (prop.getProperty("execution_env").equalsIgnoreCase("remote")) {

					switch (br.toLowerCase()) {

					case "chrome":
						ChromeOptions chromeOptions = new ChromeOptions();
						chromeOptions.setPlatformName(os.toLowerCase()); // dynamic OS
						driver = new RemoteWebDriver(new URL("http://localhost:4444"), chromeOptions);
						break;

					case "firefox":
						FirefoxOptions firefoxOptions = new FirefoxOptions();
						firefoxOptions.setPlatformName(os.toLowerCase());
						driver = new RemoteWebDriver(new URL("http://localhost:4444"), firefoxOptions);
						break;

					case "edge":
						EdgeOptions edgeOptions = new EdgeOptions();
						edgeOptions.setPlatformName(os.toLowerCase());
						driver = new RemoteWebDriver(new URL("http://localhost:4444"), edgeOptions);
						break;

					default:
						System.out.println("No matching browser");
						return;
					}
				}

				// ================= LOCAL =================
				if (prop.getProperty("execution_env").equalsIgnoreCase("local")) {

					switch (br.toLowerCase()) {
					case "chrome":
						driver = new ChromeDriver();
						break;
					case "edge":
						driver = new EdgeDriver();
						break;
					case "firefox":
						driver = new FirefoxDriver();
						break;
					default:
						System.out.println("Invalid browser name..");
						return;
					}
				}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().deleteAllCookies();// delete the cookies from the browser
		driver.get(prop.getProperty("appURL"));

	}

	@AfterClass(groups = { "Regression", "Sanity", "Master" })
	public void tearDown() {

		driver.quit();
	}

	public String randomString() {
		String generatedString = RandomStringUtils.secure().nextAlphabetic(5, 10);
		return generatedString;

	}

	public String randomAlphaNumeic() {
		String generatedString = RandomStringUtils.secure().nextAlphanumeric(7);
		return generatedString;

	}

	public String randomNumeric() {
		String generatedString = RandomStringUtils.secure().nextNumeric(10);
		return generatedString;

	}

	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);

		return targetFilePath;

	}

}
