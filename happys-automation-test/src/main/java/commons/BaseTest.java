package commons;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import pageObjects.Happys.Admin.*;
import pageObjects.Suma.UserJobResultPageObject;
import pageObjects.Suma.UserRegisterPageObject;
import pageObjects.Suma.UserLoginPageObject;

public class BaseTest {
	protected WebDriver driver;
	protected String projectPath = System.getProperty("user.dir");
	protected String browserName, appUrl;
	protected final Log log;
	protected UserRegisterPageObject registerPage;
	protected UserHomePageObject homePage;
	protected InterViewPageObject interviewPage;
	protected pageObjects.Happys.Admin.UserLoginPageObject loginPage;
	protected UserOrderPageObject orderPage;
	protected UserJudgePageObject judgePage;
	protected UserArrangePageObject arrangePage;
	protected UserAttendPageObject attendPage;
	protected UserWageWeekSupplyPageObject wwsPage;
	protected UserFirmBankingPageObject fbPage;
	protected UserBillingCalcPageObject billingcalcPage;
	protected UserBillingExportPageObject billingexportPage;
	protected UserStaffPageObject staffPage;
	protected pageObjects.Suma.UserHomePageObject sumahomePage;
	protected UserLoginPageObject sumaloginPage;
	protected UserArrangeJudgePageObject arrangejudgePage;
	protected UserArrangeMorningdutyPageObject arrangemorningdutyPage;
	protected UserWageCashSupplyPageObject wcsPage;
	protected UserWageMonthSupplyPageObject wmsPage;
	protected UserJobResultPageObject jobresultPage;
	protected UserWageImmediatelySupplyPageObject immediatePage;
	protected UserTransferRequestPageObject transferPage;


	protected BaseTest() {
		log = LogFactory.getLog(getClass());
	}

	protected void init(String browserName, String appUrl) {
		getBrowserDriver(browserName, appUrl);
		loginPage = new pageObjects.Happys.Admin.UserLoginPageObject(driver);
		homePage = new UserHomePageObject(driver);
		interviewPage = new InterViewPageObject(driver);
		orderPage = new UserOrderPageObject(driver);
		sumahomePage = new pageObjects.Suma.UserHomePageObject(driver);
		sumaloginPage = new UserLoginPageObject(driver);
		arrangejudgePage = new UserArrangeJudgePageObject(driver);
		registerPage = new UserRegisterPageObject(driver);
		judgePage = new UserJudgePageObject(driver);
		staffPage = new UserStaffPageObject(driver);
		attendPage = new UserAttendPageObject(driver);
		wwsPage = new UserWageWeekSupplyPageObject(driver);
		wcsPage = new UserWageCashSupplyPageObject(driver);
		wmsPage = new UserWageMonthSupplyPageObject(driver);
		fbPage = new UserFirmBankingPageObject(driver);
		billingcalcPage = new UserBillingCalcPageObject(driver);
		billingexportPage = new UserBillingExportPageObject(driver);
		arrangemorningdutyPage = new UserArrangeMorningdutyPageObject(driver);
		arrangePage = new UserArrangePageObject(driver);
		jobresultPage = new UserJobResultPageObject(driver);
		immediatePage = new UserWageImmediatelySupplyPageObject(driver);
		transferPage = new UserTransferRequestPageObject(driver);
	}

	protected WebDriver getBrowserDriver(String browserName, String appUrl) {

		if (browserName.equals("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		} else if (browserName.equals("h_firefox")) {
			WebDriverManager.chromedriver().setup();
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("headless");
			options.addArguments("window-size=1920x1080");
			driver = new FirefoxDriver(options);
			driver.manage().window().maximize();
		} else if (browserName.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		} else if (browserName.equals("h_chrome")) {
			WebDriverManager.chromedriver().setup();
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("download.default_directory", "C:\\Users\\DELL\\Downloads");
			prefs.put("download.prompt_for_download", false);
			prefs.put("download.directory_upgrade", true);
			prefs.put("safebrowsing.enabled", true);
			ChromeOptions options= new ChromeOptions();
			options.addArguments("--headless");
			options.setExperimentalOption("prefs", prefs);
			options.addArguments("window-size=1920x1080");
			driver = new ChromeDriver(options);
			driver.manage().window().maximize();
		} else if (browserName.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			driver.manage().window().maximize();
		} else if (browserName.equals("h_edge")) {
			WebDriverManager.chromedriver().setup();
			driver = new EdgeDriver();
			driver.manage().window().maximize();
		} else if (browserName.equals("coccoc")) {
			WebDriverManager.chromedriver().driverVersion("93.0.4577.63").setup();
			ChromeOptions options = new ChromeOptions();
			driver = new ChromeDriver(options);
			driver.manage().window().maximize();

		} else {
			throw new RuntimeException("Browser name invalid.");
		}
		driver.get(appUrl);
		return driver;

	}
	public WebDriver getDriverInstance() {
		return this.driver;
	}
	public int generateFakeNumber() {
		Random rand = new Random();
		return rand.nextInt(999999999);
	}

	public int generateFakeNumber_1() {
		Random rand = new Random();
		return rand.nextInt(8999) + 1000;
	}

	public int generateFakeNumber_2() {
		Random rand = new Random();
		return rand.nextInt(8999) + 1000;
	}
}
