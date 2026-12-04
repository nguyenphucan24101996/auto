package testcases.happys.user;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import commons.BaseTest;
import pageObjects.Happys.Admin.UserLoginPageObject;
import pageObjects.Happys.Admin.InterViewPageObject;
import pageObjects.Happys.Admin.UserHomePageObject;

public class Create_Interview extends BaseTest {
	String id, password;
	private UserHomePageObject homePage;
	private UserLoginPageObject loginPage;
	private InterViewPageObject interviewPage;
	private WebDriver driver;
	String projectPath = System.getProperty("user.dir");
	String phonenumber1, phonenumber2, lastname,toDay;

	@Parameters({ "browser", "url" })
	@BeforeClass
	public void beforeClass(String browserName, String appUrl) {
		System.out.println("Run on" + browserName);
		driver = getBrowserDriver(browserName, appUrl);
		id = "kozo_annp";
		password = "Phucan1!";
		loginPage = new UserLoginPageObject(driver);
		homePage = new UserHomePageObject(driver);
		interviewPage = new InterViewPageObject(driver);
		loginPage.loginAsuser(id, password);
		toDay = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

	}

	@Test
	public void Register_Inter() {
		homePage.clickToMenu();
//		homePage.clickIconclosedebug();
		homePage.clickToInterView();
		interviewPage.registerInterview(toDay);
		interviewPage.inputhourTocalendarinterview("interview20", "100(0)");
		interviewPage.inputhourTocalendarinterview("interview21", "100(0)");
		interviewPage.inputhourTocalendarinterview("interview22", "100(0)");
		interviewPage.inputhourTocalendarinterview("interview23", "100(0)");
		interviewPage.inputhourTocalendarinterview("interview24", "100(0)");
		interviewPage.clickTosubmitbutton();
		interviewPage.verifyAlter("変更を保存しました。");
		//
	}

	public int generateFakeNumber_1() {
		Random rand = new Random();
		return rand.nextInt(9999) + 1000;
	}

	public int generateFakeNumber_2() {
		Random rand = new Random();
		return rand.nextInt(9999) + 1000;
	}

}
