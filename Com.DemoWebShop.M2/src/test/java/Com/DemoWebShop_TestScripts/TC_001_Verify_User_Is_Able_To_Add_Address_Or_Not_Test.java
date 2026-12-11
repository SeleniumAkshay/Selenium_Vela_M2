package Com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.Addresses_Page;
import Com.DemoWebShop_POM.NewAddress_Page;

public class TC_001_Verify_User_Is_Able_To_Add_Address_Or_Not_Test extends BaseTest {

	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException {
		System.out.println("Add Address Script");
		webDriverUtil.javaScriptClick(driver, homePage.getAddressesBtn());

		Addresses_Page addressesPage = new Addresses_Page(driver);
		webDriverUtil.javaScriptClick(driver, addressesPage.getAddNewBtn());

		NewAddress_Page addAddressPage = new NewAddress_Page(driver);
		addAddressPage.getFirstNameTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 0));
		addAddressPage.getLastNameTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 1));
		addAddressPage.getEmailTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 2));

		webDriverUtil.selectByVisibleText(addAddressPage.getCountryDropDown(),
				fileUtil.readDataFromExcelFile("Sheet1", 1, 3));

		addAddressPage.getCityTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 4));
		addAddressPage.getAddress1TextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 5));
		addAddressPage.getZipCodeTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 6));
		addAddressPage.getPhoneNumberTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 7));
		addAddressPage.getSaveBtn().click();

		Thread.sleep(3000);
		webDriverUtil.captureWebPageScreenshot(driver);

	}

}
