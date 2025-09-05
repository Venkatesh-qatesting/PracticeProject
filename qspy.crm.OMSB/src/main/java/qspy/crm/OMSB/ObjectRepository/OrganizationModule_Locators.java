package qspy.crm.OMSB.ObjectRepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import qspy.crm.OMSB.GenricLibrary.FileUtility;
import qspy.crm.OMSB.GenricLibrary.SeleniumUtility;

public class OrganizationModule_Locators {
	SeleniumUtility selutil = new SeleniumUtility();

	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement createOrganization;

	@FindBy(xpath = "//input[@name='accountname']")
	private WebElement organizationName;

	@FindBy(xpath = "//input[@name='website']")
	private WebElement website;

	@FindBy(xpath = "//input[@id='phone']")
	private WebElement phoneNo;

	@FindBy(xpath = "//input[@id='employees']")
	private WebElement employees;

	@FindBy(xpath = "//input[@id='email1']")
	private WebElement emailId;

	@FindBy(xpath = "//input[@id='ownership']")
	private WebElement ownership;

	@FindBy(xpath = "//select[@name='industry']")
	private WebElement industryDropdown;

	@FindBy(xpath = "//select[@name='rating']")
	private WebElement ratingDropdown;

	@FindBy(xpath = "//select[@name='accounttype']")
	private WebElement typeDropdown;

	@FindBy(xpath = "//input[@id='siccode']")
	private WebElement siccode;

	@FindBy(xpath = "//input[@id='tickersymbol']")
	private WebElement tickerSymbol;

	@FindBy(xpath = "//input[@name='annual_revenue']")
	private WebElement annualRevenue;

	@FindBy(xpath = "//input[@value='U']")
	private WebElement userAssignedRadioButton;

	@FindBy(xpath = "//input[@value='T']")
	private WebElement groupAssignedRadioButton;

	@FindBy(xpath = "//select[@name='assigned_user_id']")
	private WebElement assignedToDropdown;

	@FindBy(xpath = "//input[@name='notify_owner']")
	private WebElement notifyOwnerCheckBox;

	@FindBy(xpath = "//textarea[@name='bill_street']")
	private WebElement billingAddressTextArea;

	@FindBy(xpath = "//textarea[@name='ship_street']")
	private WebElement shipingAddressTextArea;

	@FindBy(xpath = "//input[@id='bill_pobox']")
	private WebElement billingPOBox;

	@FindBy(xpath = "//input[@id='ship_pobox']")
	private WebElement shippingPOBox;

	@FindBy(xpath = "//input[@id='bill_city']")
	private WebElement billingCity;

	@FindBy(xpath = "//input[@id='ship_city']")
	private WebElement shippingCity;

	@FindBy(xpath = "//input[@id='bill_state']")
	private WebElement billingState;

	@FindBy(xpath = "//input[@id='ship_state']")
	private WebElement shippingState;

	@FindBy(xpath = "//input[@id='bill_code']")
	private WebElement billingPostalCode;

	@FindBy(xpath = "//input[@id='ship_code']")
	private WebElement shippingPostalCode;

	@FindBy(xpath = "//input[@id='bill_country']")
	private WebElement billingCountry;

	@FindBy(xpath = "//input[@id='ship_country']")
	private WebElement shippingCountry;

	@FindBy(xpath = "//textarea[@name='description']")
	private WebElement descriptionTextArea;

	@FindBy(xpath = "(//input[@class='crmbutton small save'])[2]")
	private WebElement saveButton;

	@FindBy(xpath = "(//input[@class='crmbutton small cancel'])[2]")
	private WebElement cancelButton;

	@FindBy(xpath = "//span[@class='dvHeaderText']")
	private WebElement confirmationPageHeader;

	public SeleniumUtility getSelutil() {
		return selutil;
	}

	public WebElement getConfirmationPageHeader() {
		return confirmationPageHeader;
	}

	public OrganizationModule_Locators(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateOrganization() {
		return createOrganization;
	}

	public WebElement getOrganizationName() {
		return organizationName;
	}

	public WebElement getWebsite() {
		return website;
	}

	public WebElement getPhoneNo() {
		return phoneNo;
	}

	public WebElement getEmployees() {
		return employees;
	}

	public WebElement getEmailId() {
		return emailId;
	}

	public WebElement getOwnership() {
		return ownership;
	}

	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}

	public WebElement getRatingDropdown() {
		return ratingDropdown;
	}

	public WebElement getTypeDropdown() {
		return typeDropdown;
	}

	public WebElement getSiccode() {
		return siccode;
	}

	public WebElement getAnnualRevenue() {
		return annualRevenue;
	}

	public WebElement getUserAssignedRadioButton() {
		return userAssignedRadioButton;
	}

	public WebElement getGroupAssignedRadioButton() {
		return groupAssignedRadioButton;
	}

	public WebElement getAssignedToDropdown() {
		return assignedToDropdown;
	}

	public WebElement getNotifyOwnerCheckBox() {
		return notifyOwnerCheckBox;
	}

	public WebElement getBillingAddressTextArea() {
		return billingAddressTextArea;
	}

	public WebElement getShipingAddressTextArea() {
		return shipingAddressTextArea;
	}

	public WebElement getBillingPOBox() {
		return billingPOBox;
	}

	public WebElement getShippingPOBox() {
		return shippingPOBox;
	}

	public WebElement getBillingCity() {
		return billingCity;
	}

	public WebElement getShippingCity() {
		return shippingCity;
	}

	public WebElement getBillingState() {
		return billingState;
	}

	public WebElement getShippingState() {
		return shippingState;
	}

	public WebElement getBillingPostalCode() {
		return billingPostalCode;
	}

	public WebElement getShippingPostalCode() {
		return shippingPostalCode;
	}

	public WebElement getBillingCountry() {
		return billingCountry;
	}

	public WebElement getShippingCountry() {
		return shippingCountry;
	}

	public WebElement getDescriptionTextArea() {
		return descriptionTextArea;
	}

	public WebElement getTickerSymbol() {
		return tickerSymbol;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getCancelButton() {
		return cancelButton;
	}

	public void createOrganization() {
		createOrganization.click();
	}

	public void organizationDetails(String organizationName, String Website, String phoneNo, String emailId,
			String ownerName) {
		getOrganizationName().sendKeys(organizationName);
		getWebsite().sendKeys(Website);
		getPhoneNo().sendKeys(phoneNo);
		getEmailId().sendKeys(emailId);
		getOwnership().sendKeys(ownerName);
	}

	public void OrganizationDeatils(String tickerSymbol, String sicCode, String AnnualRevenue,
			WebElement AssignedRadioButton, WebElement notifyOwnerCheckBox) {
		getTickerSymbol().sendKeys(tickerSymbol);
		getSiccode().sendKeys(sicCode);
		getAnnualRevenue().sendKeys(AnnualRevenue);
		if (AssignedRadioButton.equals(getUserAssignedRadioButton())) {
			getUserAssignedRadioButton().click();
		} else {
			getGroupAssignedRadioButton().click();
		}
		if (notifyOwnerCheckBox.equals(getNotifyOwnerCheckBox())) {
			getNotifyOwnerCheckBox().click();
		} else {
			getNotifyOwnerCheckBox().clear();
		}
	}

	public void organizationType(WebElement option, String excelData) throws EncryptedDocumentException, IOException {
		selutil.dropdownSelectByVisibleText(option, excelData);
	}

	public void billingAddress(String billAddress, String billCity, String billState, String billCountry,
			String billPostalCode, String billPOBox, String shipAddress, String shipCity, String shipState,
			String shipCountry, String shipPostalCode, String shipPOBox, String Description)
			throws InterruptedException {
		getBillingAddressTextArea().sendKeys(billAddress);
		getBillingCity().sendKeys(billCity);
		getBillingState().sendKeys(billState);
		getBillingCountry().sendKeys(billCountry);
		getBillingPostalCode().sendKeys(billPostalCode);
		getBillingPOBox().sendKeys(billPOBox);
		getShipingAddressTextArea().sendKeys(shipAddress);
		getShippingCity().sendKeys(shipCity);
		getShippingState().sendKeys(shipState);
		getShippingCountry().sendKeys(shipCountry);
		getShippingPostalCode().sendKeys(shipPostalCode);
		getShippingPOBox().sendKeys(shipPOBox);
		getDescriptionTextArea().sendKeys(Description);
	}

}
