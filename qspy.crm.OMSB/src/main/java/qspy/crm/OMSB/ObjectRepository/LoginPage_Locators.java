package qspy.crm.OMSB.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage_Locators {
	@FindBy(name = "user_name")
	private WebElement UsernameTextField;

	@FindBy(name = "user_password")
	private WebElement PasswordTextFIeld;

	@FindBy(id = "submitButton")
	private WebElement LoginButton;

	public LoginPage_Locators(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsernameTextField() {
		return UsernameTextField;
	}

	public WebElement getPasswordTextFIeld() {
		return PasswordTextFIeld;
	}

	public WebElement getLoginButton() {
		return LoginButton;
	}

	// Business Logic Or Generic Method
	public void login(WebDriver driver, String Username, String Password) {
		LoginPage_Locators lp = new LoginPage_Locators(driver);
		lp.getUsernameTextField().sendKeys(Username);
		lp.getPasswordTextFIeld().sendKeys(Password);
		lp.getLoginButton().click();
	}
}
