package Com.DemoWebShop_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Com.DemoWebShop_POM.Home_Page;
import Com.DemoWebShop_POM.Login_Page;
import Com.DemoWebShop_POM.Welcome_Page;

public class BaseTest {

	public ExtentSparkReporter spark;
	public ExtentReports reports;
	public ExtentTest test;
	public FileUtility fileUtil = new FileUtility();
	public WebDriver driver;
	public static WebDriver sDriver;
	public Welcome_Page welcomePage;
	public Login_Page loginPage;
	public Home_Page homePage;
	public WebDriverUtility webDriverUtil = new WebDriverUtility();

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before Suite DataBase");
	}

	@BeforeTest
	public void beforeTest() {

		System.out.println("Before Test");
		spark = new ExtentSparkReporter(FrameWorkConstants.reportsPath);
		reports = new ExtentReports();
		reports.attachReporter(spark);
		test = reports.createTest("DemoWebShop");

	}

	@BeforeClass
	public void beforeClass() throws IOException {
		System.out.println("Before Class");
//		String browser = fileUtil.readDataFromPropertyFile("browserName");
//		String url = fileUtil.readDataFromPropertyFile("url");
		
		String browser=System.getProperty("browserName");
		String url=System.getProperty("baseUrl");

		if (browser.equalsIgnoreCase("chrome")) {
			System.out.println("Chrome Browser");
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			System.out.println("Edge Browser");
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			System.out.println("Firefox Browser");
			driver = new FirefoxDriver();
		} else {
			System.out.println("Please pass the correct browser name");
		}

		sDriver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);

	}

	@BeforeMethod
	public void beforeMethod() throws IOException {
		System.out.println("Before Method");
		welcomePage = new Welcome_Page(driver);
		welcomePage.getLoginBtn().click();

		loginPage = new Login_Page(driver);
		loginPage.getEmailTextField().sendKeys(fileUtil.readDataFromPropertyFile("username"));
		loginPage.getPasswordTextField().sendKeys(fileUtil.readDataFromPropertyFile("password"));
		loginPage.getLoginBtn().click();

		homePage = new Home_Page(driver);

	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("After Method");
		homePage.getLogOutBtn().click();
	}

	@AfterClass
	public void afterClass() throws InterruptedException {
		System.out.println("After Class");
		Thread.sleep(3000);
		driver.quit();
	}

	@AfterTest
	public void afterTest() {
		System.out.println("After Test");
		reports.flush();
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("After Suite Disconnect DataBase");
	}

}
