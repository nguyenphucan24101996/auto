package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commons.BasePage;
import pageUIs.Happys.Admin.BasePageUI;
import pageUIs.Happys.Admin.JudgePageUI;

public class UserJudgePageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;
	

	public UserJudgePageObject(WebDriver driver) {
		this.driver = driver;

	}
	public UserJudgePageObject clickTodetails(String phonenumber) {
		waitForElementClickAble(driver, JudgePageUI.DETAILS_LINK,phonenumber);
		clickToElement(driver, JudgePageUI.DETAILS_LINK,phonenumber);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	
	public UserJudgePageObject sendkeyTo_field(String field,String index,String text) {
		waitForElementVisible(driver, JudgePageUI.DYNAMIC_TEXTBOX_INDEX,field,index,text);
		sendkeyToElement(driver, JudgePageUI.DYNAMIC_TEXTBOX_INDEX,text,field,index);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	
	public UserJudgePageObject sendkeyTo_field(String field,String text) {
		waitForElementVisible(driver, JudgePageUI.DYNAMIC_TEXTBOX_NOINDEX,field,text);
		sendkeyToElement(driver, JudgePageUI.DYNAMIC_TEXTBOX_NOINDEX,text,field);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	public UserJudgePageObject inputToemergency_tel(String field,String text) {
		waitForElementVisible(driver, JudgePageUI.DYNAMIC_EMERGENCY_TEL,field,text);
		sendkeyToElement(driver, JudgePageUI.DYNAMIC_EMERGENCY_TEL,text,field);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	
	public UserJudgePageObject selectTo_Situation(String option) {
		waitForElementVisible(driver, JudgePageUI.FORM_USER_SITUATION);
		selectItemInDefaultDropdown(driver, JudgePageUI.FORM_USER_SITUATION,option);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	public UserJudgePageObject selectTo_Checkidcard(String option) {
		waitForElementVisible(driver, JudgePageUI.CHECKED_ID_CARD);
		selectItemInDefaultDropdown(driver, JudgePageUI.CHECKED_ID_CARD,option);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}

	
	public UserJudgePageObject checkTo_checkbox(String field) {
		waitForElementClickAble(driver, JudgePageUI.DYNAMIC_CHECKBOX,field);
		checkToCheckBox(driver, JudgePageUI.DYNAMIC_CHECKBOX,field);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	public UserJudgePageObject clickTo_submit() {
		waitForElementClickAble(driver, JudgePageUI.SUBMIT_BUTTON);
		clickToElement(driver, JudgePageUI.SUBMIT_BUTTON);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	public UserJudgePageObject clickTo_approve() {
		waitForElementClickAble(driver, JudgePageUI.APPROVE_BUTTON);
		clickToElement(driver, JudgePageUI.APPROVE_BUTTON);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	public UserJudgePageObject scrollTo_element() {
		waitForElementClickAble(driver, JudgePageUI.SUBMIT_BUTTON);
		clickToElement(driver, JudgePageUI.SUBMIT_BUTTON);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	public UserJudgePageObject scrollTo_Moviecheckdate() {
		waitForElementVisible(driver, JudgePageUI.MOVIE_CHECK_DATE);
		scrollToElement(driver, JudgePageUI.MOVIE_CHECK_DATE);
		return HappysPageGeneratorManager.getJudgePage(driver);
	}
	public UserJudgePageObject verifyToAlter_success(String altert) {
		waitForElementVisible(driver, JudgePageUI.ALTERT_SUCCESS);
		Assert.assertEquals(getElementText(driver, JudgePageUI.ALTERT_SUCCESS), altert);
		return HappysPageGeneratorManager.getJudgePage(driver);
		
	}
	public UserStaffPageObject openStaffPage() {
		waitForElementClickAble(driver, BasePageUI.LOGO);
		clickToElement(driver, BasePageUI.LOGO);
		waitForElementClickAble(driver, BasePageUI.STAFF_MANAGEMENT);
		clickToElement(driver, BasePageUI.STAFF_MANAGEMENT);
		waitForElementClickAble(driver, BasePageUI.STAFF_LIST);
		clickToElement(driver, BasePageUI.STAFF_LIST);
		//openPageUrl(driver, BasePageData.STAFF_LIST_LINK);
		return HappysPageGeneratorManager.getStaffPage(driver);

	}
}
	