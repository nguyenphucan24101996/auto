package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;

public class HappysPageGeneratorManager {

	public static UserLoginPageObject getUserLoginPage(WebDriver driver) {
		return new UserLoginPageObject(driver);
	}

	public static UserHomePageObject getHomePage(WebDriver driver) {
		return new UserHomePageObject(driver);

	}

	public static InterViewPageObject getInterviewPage(WebDriver driver) {
		return new InterViewPageObject(driver);
		
	}
	public static UserOrderPageObject getOrderPage(WebDriver driver) {
		return new UserOrderPageObject(driver);
		
	}
	public static UserJudgePageObject getJudgePage(WebDriver driver) {
		return new UserJudgePageObject(driver);
		
	}
	public static UserStaffPageObject getStaffPage(WebDriver driver) {
		return new UserStaffPageObject(driver);
		
	}
	public static UserArrangePageObject getArrangePage(WebDriver driver) {
		return new UserArrangePageObject(driver);
		
	}
	public static UserArrangeMorningdutyPageObject getArrangeMorningDutyPage(WebDriver driver) {
		return new UserArrangeMorningdutyPageObject(driver);
		
	}
	public static UserAttendPageObject getAttendPage(WebDriver driver) {
		return new UserAttendPageObject(driver);
		
	}
	public static UserWageWeekSupplyPageObject getWageWeekSupplyPage(WebDriver driver) {
		return new UserWageWeekSupplyPageObject(driver);
		
	}
	public static UserFirmBankingPageObject getFirmBankingPage(WebDriver driver) {
		return new UserFirmBankingPageObject(driver);
		
	}
	public static UserBillingCalcPageObject getBillingCalcPage(WebDriver driver) {
		return new UserBillingCalcPageObject(driver);
		
	}
	public static UserBillingExportPageObject getBillingExportPage(WebDriver driver) {
		return new UserBillingExportPageObject(driver);
		
	}
	public static UserArrangeJudgePageObject getArrangeJudgePage (WebDriver driver) {
		return new UserArrangeJudgePageObject(driver);
		
	}
	
	public static UserWageCashSupplyPageObject getWageCashSupplyPage (WebDriver driver) {
		return new UserWageCashSupplyPageObject(driver);
		
	}
	public static UserWageMonthSupplyPageObject getWageMonthSupplyPage (WebDriver driver) {
		return new UserWageMonthSupplyPageObject(driver);
		
	}
	public static UserWageImmediatelySupplyPageObject getWageImmediatelySupplyPage (WebDriver driver) {
		return new UserWageImmediatelySupplyPageObject(driver);

	}
	public static UserTransferRequestPageObject getTransferRequestPage (WebDriver driver) {
		return new UserTransferRequestPageObject(driver);

	}


}
