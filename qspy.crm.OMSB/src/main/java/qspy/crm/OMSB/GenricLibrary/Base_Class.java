package qspy.crm.OMSB.GenricLibrary;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import qspy.crm.OMSB.ObjectRepository.HomePage_Locators;
import qspy.crm.OMSB.ObjectRepository.LoginPage_Locators;

public class Base_Class {
	public static WebDriver driver;
	SeleniumUtility selutil = new SeleniumUtility();
	FileUtility file = new FileUtility();
	LoginPage_Locators lp = new LoginPage_Locators(driver);

	@BeforeSuite
	public void connectToDatabase() {
		Reporter.log("Database Connected Successfully", true);
	}

	@BeforeTest
	public void launchBrowser() throws IOException {
		driver = new ChromeDriver();
		selutil.maximiseBrowser(driver);
		selutil.implicitWait(driver);
		String URL = file.getPropertyFile("url");
		driver.get(URL);

	}

	@BeforeMethod
	public void login() throws IOException {
		String Username = file.getPropertyFile("username");
		String PW = file.getPropertyFile("password");
		lp.login(driver, Username, PW);
	}

	@AfterMethod
	public void logout() {
		HomePage_Locators hp = new HomePage_Locators(driver);
		selutil.implicitWait(driver);
		hp.logout(driver);
	}

	@AfterTest
	public void closeBrowser() {
		selutil.closeBrowser(driver);
	}

	@AfterSuite
	public void disConnectToDatabase() {
		Reporter.log("Disconnected To Database", true);
	}

}
