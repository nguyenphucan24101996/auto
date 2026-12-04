package testcases.happys.user;

import com.aventstack.extentreports.Status;
import commons.BasePage;
import commons.BaseTest;
import commons.GlobalConstants;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import reportConfig.ExtentTestManager;

import java.lang.reflect.Method;

public class debugabc extends BaseTest {
	String id, password, birthday, year, month, date, happys_id, happys_password;
	public String note = "";
	private BasePage basePage;
	//	private WebDriver driver;
	String projectPath = System.getProperty("user.dir");
	String phonenumber, phonenumber0, phonenumber1, phonenumber2, emergency_tel, toDay, lastname, emailAddress;


	@Parameters({ "browser", "url" })
	@BeforeClass
	public void beforeClass(String browserName, String appUrl) {
		System.out.println("Run on " + browserName);
		init(browserName, appUrl);
		basePage = new BasePage();
		phonenumber0 = GlobalConstants.phonenum;
		phonenumber1 = String.valueOf(generateFakeNumber_1());
		phonenumber2 = String.valueOf(generateFakeNumber_2());
		phonenumber = phonenumber0 + "-" + phonenumber1 + "-" + phonenumber2;
		emailAddress = "antest" + generateFakeNumber() + generateFakeNumber_2() +  GlobalConstants.tail_email;
		lastname = "Create" + " " + generateFakeNumber();
		note = "ABC" + generateFakeNumber_2();
	}

	@Test
	public void TC_09_Firm_Banking_Export_With_WeekSupply(Method method) throws Exception {
		ExtentTestManager.startTest(method.getName(), "Firm Banking Export");
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 14 - Calculator Wage");		basePage.openPageUrl(driver, GlobalConstants.FIRMBANKING_LINK);
		loginPage.loginAsuser("test_user","123456");
		fbPage.openPageUrl(driver, GlobalConstants.FIRMBANKING_LINK);
		fbPage.sendkeyTo_staffField("スタッフNo.", "100000361");
		fbPage.sendkeyTo_staffField("～", "100000361");
		fbPage.clickTo_buttonSearch();
		fbPage.sleepInSecond(4);
		fbPage.checkTo_checkBox("100000361");
		fbPage.clickTo_fbButton();
		fbPage.sendkeyTo_transferDate();
		fbPage.selectTo_transferType();
		fbPage.clickTo_transfer();
		fbPage.sleepInSecond(2);
		fbPage.clickTo_buttonOk();
		fbPage.sleepInSecond(5);
		fbPage.checkTo_downloadFileTxt();
	}

	@AfterClass
	public void afterClass() {
		//driver.quit();
	}
}
