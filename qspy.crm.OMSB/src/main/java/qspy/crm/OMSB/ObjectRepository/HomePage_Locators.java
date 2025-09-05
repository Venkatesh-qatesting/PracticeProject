package qspy.crm.OMSB.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import qspy.crm.OMSB.GenricLibrary.SeleniumUtility;

public class HomePage_Locators {

	@FindBy(xpath = "//td[@class='small']/child::img[@src='themes/softed/images/user.PNG']")
	private WebElement logoutImage;

	@FindBy(linkText = "Sign Out")
	private WebElement logoutButton;

	@FindBy(linkText = "Calendar")
	private WebElement calendarModule;

	@FindBy(linkText = "Leads")
	private WebElement leadsModule;

	@FindBy(linkText = "Organizations")
	private WebElement organizationsModule;

	@FindBy(linkText = "Contacts")
	private WebElement contactsModule;

	@FindBy(linkText = "Opportunities")
	private WebElement opportunitiesModule;

	@FindBy(linkText = "Products")
	private WebElement productsModule;

	@FindBy(linkText = "Documents")
	private WebElement documentsModule;

	@FindBy(linkText = "Email")
	private WebElement emailModule;

	@FindBy(linkText = "Trouble Tickets")
	private WebElement troubleTicketsModule;

	@FindBy(linkText = "Dashboard")
	private WebElement dashboardModule;

	@FindBy(xpath = "//a[.='More']")
	private WebElement moreModule;

	public WebElement getLogoutImage() {
		return logoutImage;
	}

	public WebElement getLogoutButton() {
		return logoutButton;
	}

	public WebElement getCalendarModule() {
		return calendarModule;
	}

	public WebElement getLeadsModule() {
		return leadsModule;
	}

	public WebElement getOrganizationsModule() {
		return organizationsModule;
	}

	public WebElement getContactsModule() {
		return contactsModule;
	}

	public WebElement getOpportunitiesModule() {
		return opportunitiesModule;
	}

	public WebElement getProductsModule() {
		return productsModule;
	}

	public WebElement getDocumentsModule() {
		return documentsModule;
	}

	public WebElement getEmailModule() {
		return emailModule;
	}

	public WebElement getTroubleTicketsModule() {
		return troubleTicketsModule;
	}

	public WebElement getDashboardModule() {
		return dashboardModule;
	}

	public WebElement getMoreModule() {
		return moreModule;
	}

	public HomePage_Locators(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void logout(WebDriver driver) {
		SeleniumUtility selutil = new SeleniumUtility();
		HomePage_Locators hp = new HomePage_Locators(driver);
		WebElement logoutImg = hp.getLogoutImage();
		selutil.mouseHoverAction(driver, logoutImg);
		hp.getLogoutButton().click();
	}

}
