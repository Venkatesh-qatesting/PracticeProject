package OrganizationPage;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import qspy.crm.OMSB.GenricLibrary.Base_Class;
import qspy.crm.OMSB.GenricLibrary.FileUtility;
import qspy.crm.OMSB.GenricLibrary.Listners_Class;
import qspy.crm.OMSB.GenricLibrary.SeleniumUtility;
import qspy.crm.OMSB.ObjectRepository.HomePage_Locators;
import qspy.crm.OMSB.ObjectRepository.OrganizationModule_Locators;

@Listeners(Listners_Class.class)
public class Create_Organization extends Base_Class {
	FileUtility file = new FileUtility();
	SeleniumUtility selutil = new SeleniumUtility();

	@Test
	public void createOrganization() throws EncryptedDocumentException, IOException, InterruptedException {
		OrganizationModule_Locators orgmod = new OrganizationModule_Locators(driver);
		HomePage_Locators hp = new HomePage_Locators(driver);
		hp.getOrganizationsModule().click();
		orgmod.createOrganization();
		String organizationName = file.readExcelFileStringData("testingData", 2, 0);
		String website = file.readExcelFileStringData("testingData", 1, 1);
		String PhoneNo = file.readExcelFileStringData("testingData", 1, 2);
		String EmployeesCount = file.readExcelFileStringData("testingData", 1, 3);
		String emailId = file.readExcelFileStringData("testingData", 1, 4);
		String Ownership = file.readExcelFileStringData("testingData", 1, 5);
		orgmod.organizationDetails(organizationName, website, PhoneNo, emailId, Ownership);
		WebElement IndustryOption = orgmod.getIndustryDropdown();
		String IndustryExcelData = file.readExcelFileStringData("testingData", 1, 6);
		orgmod.organizationType(IndustryOption, IndustryExcelData);
		WebElement RatingOption = orgmod.getRatingDropdown();
		String excelDataRating = file.readExcelFileStringData("testingData", 1, 7);
		orgmod.organizationType(RatingOption, excelDataRating);
		WebElement TypeOption = orgmod.getTypeDropdown();
		String excelDataType = file.readExcelFileStringData("testingData", 1, 8);
		orgmod.organizationType(TypeOption, excelDataType);
		String sicCode = file.readExcelFileStringData("testingData", 1, 9);
		String tickerSymbol = file.readExcelFileStringData("testingData", 1, 10);
		String AnnualRevenue = file.readExcelFileStringData("testingData", 1, 11);
		String AssignedTo = file.readExcelFileStringData("testingData", 1, 12);
		WebElement AssignedRadioButton;
		if (AssignedTo.equalsIgnoreCase("users")) {
			AssignedRadioButton = orgmod.getUserAssignedRadioButton();
		} else {
			AssignedRadioButton = orgmod.getGroupAssignedRadioButton();
		}
		String notifyOwner = file.readExcelFileStringData("testingData", 1, 13);
		WebElement notifyOwnerCheckBox;
		if (notifyOwner.equalsIgnoreCase("yes")) {
			notifyOwnerCheckBox = orgmod.getNotifyOwnerCheckBox();
		} else {
			notifyOwnerCheckBox = orgmod.getNotifyOwnerCheckBox();
		}
		orgmod.OrganizationDeatils(tickerSymbol, sicCode, AnnualRevenue, AssignedRadioButton, notifyOwnerCheckBox);
		String BillAddress = file.readExcelFileStringData("testingData", 1, 14);
		String ShipAddress = file.readExcelFileStringData("testingData", 1, 15);
		String BillPoBox = file.readExcelFileStringData("testingData", 1, 16);
		String ShipPoBox = file.readExcelFileStringData("testingData", 1, 17);
		String BillCity = file.readExcelFileStringData("testingData", 1, 18);
		String ShipCity = file.readExcelFileStringData("testingData", 1, 19);
		String BillState = file.readExcelFileStringData("testingData", 1, 20);
		String ShipState = file.readExcelFileStringData("testingData", 1, 21);
		String BillPostalCode = file.readExcelFileStringData("testingData", 1, 22);
		String ShipPostalCode = file.readExcelFileStringData("testingData", 1, 23);
		String BillCountry = file.readExcelFileStringData("testingData", 1, 24);
		String ShipCountry = file.readExcelFileStringData("testingData", 1, 25);
		String Description = file.readExcelFileStringData("testingData", 1, 26);
		orgmod.billingAddress(BillAddress, BillCity, BillState, BillCountry, BillPostalCode, BillPoBox, ShipAddress,
				ShipCity, ShipState, ShipCountry, ShipPostalCode, ShipPoBox, Description);
		selutil.explicitWaitAlert(driver);
		orgmod.getSaveButton().click();
	}

	@Test(/*dependsOnMethods = { "createOrganization" }*/)
	public void closeOrganizationPage1() {
		OrganizationModule_Locators orgmod = new OrganizationModule_Locators(driver);
		HomePage_Locators hp = new HomePage_Locators(driver);
		hp.getOrganizationsModule().click();
		orgmod.createOrganization();
		orgmod.getCancelButton().click();

	}
}
