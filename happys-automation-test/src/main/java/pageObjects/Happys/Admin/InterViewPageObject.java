package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commons.BasePage;
import pageUIs.Happys.Admin.BasePageUI;
import pageUIs.Happys.Admin.HomePageUI;
import pageUIs.Happys.Admin.InterviewPageUI;
//import datatest.*;

public class InterViewPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	
	public InterViewPageObject (WebDriver driver) {
	this.driver = driver;

}	
	public InterViewPageObject clickToMenu() {
		waitForElementClickAble(driver, HomePageUI.STAFF_MENU);
		clickToElement(driver, HomePageUI.STAFF_MENU);
		return HappysPageGeneratorManager.getInterviewPage(driver);

		
	}
	
	public InterViewPageObject clickToInterView() {
		waitForElementClickAble(driver, HomePageUI.INTERVIEW_LINK);
		clickToElement(driver, HomePageUI.INTERVIEW_LINK);
		return HappysPageGeneratorManager.getInterviewPage(driver);
	}
	
	public InterViewPageObject registerInterview(String value) {
		waitForElementClickAble(driver, InterviewPageUI.DYMAMIC_BUTOTN_REGISTER_INTERVIEW,value);
		clickToElementByJS(driver, InterviewPageUI.DYMAMIC_BUTOTN_REGISTER_INTERVIEW,value);
		return HappysPageGeneratorManager.getInterviewPage(driver);


	}
	
	public InterViewPageObject scrollPage() {
		scrollToBottomPage(driver);
		return HappysPageGeneratorManager.getInterviewPage(driver);
	}
	public InterViewPageObject inputhourTocalendarinterview(String value, String hour) {
		waitForElementVisible(driver, BasePageUI.DYMANICPAGE_HOUR_INTERVIEW, value );
		sendkeyToElement(driver, BasePageUI.DYMANICPAGE_HOUR_INTERVIEW ,hour,value);
		return HappysPageGeneratorManager.getInterviewPage(driver);

	}
	public InterViewPageObject clickTosubmitbutton() {
		waitForElementClickAble(driver, HomePageUI.SUBMIT_BUTTON);
		clickToElement(driver, HomePageUI.SUBMIT_BUTTON);
		return HappysPageGeneratorManager.getInterviewPage(driver);

		
	}
	public InterViewPageObject verifyAlter(String altert) {
		waitForElementVisible(driver, InterviewPageUI.ALTERT_CONFIRM);
		Assert.assertEquals(getElementText(driver, InterviewPageUI.ALTERT_CONFIRM), altert);
		return HappysPageGeneratorManager.getInterviewPage(driver);
	}
	
}