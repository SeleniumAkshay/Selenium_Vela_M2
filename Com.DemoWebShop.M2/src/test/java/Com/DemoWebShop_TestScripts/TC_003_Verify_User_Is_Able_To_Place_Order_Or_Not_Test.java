package Com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.Book_Page;
import Com.DemoWebShop_POM.CheckOut_Page;
import Com.DemoWebShop_POM.ShoppingCart_Page;

public class TC_003_Verify_User_Is_Able_To_Place_Order_Or_Not_Test extends BaseTest {

	@Test
	public void placeOrder() throws IOException, InterruptedException {
		System.out.println("Place Order Script");
		homePage.getSerachTextField().sendKeys(fileUtil.readDataFromPropertyFile("productName"));
		homePage.getSearchBtn().click();

		Book_Page bookPage = new Book_Page(driver);
		webDriverUtil.javaScriptClick(driver, bookPage.getAddToCartBtn());
		bookPage.getShoppingCartBtn().click();

		ShoppingCart_Page cartPage = new ShoppingCart_Page(driver);
		cartPage.getTermsofserviceCheckBox().click();
		cartPage.getCheckoutBtn().click();

		CheckOut_Page checkOutPage = new CheckOut_Page(driver);
		checkOutPage.getContinueBtn().get(0).click();
		checkOutPage.getContinueBtn().get(1).click();
		checkOutPage.getContinueBtn().get(2).click();
		checkOutPage.getContinueBtn().get(3).click();
		checkOutPage.getContinueBtn().get(4).click();
		checkOutPage.getConfirmBtn().click();
		checkOutPage.getOrderDetailsLink().click();
		Thread.sleep(2000);
		webDriverUtil.captureWebPageScreenshot(driver);

	}

}
