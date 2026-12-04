package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.BasePage;
import pageUIs.Happys.Admin.AttendPageUI;

public class UserAttendPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;
	public static String StaffID_Value = "";

	public UserAttendPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserAttendPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, AttendPageUI.DYMANIC_FIELD_SEARCH, field);
		sendkeyToElement(driver, AttendPageUI.DYMANIC_FIELD_SEARCH, value, field);
		return HappysPageGeneratorManager.getAttendPage(driver);
	}

	
	public UserAttendPageObject clickTo_buttonsearch() {
		waitForElementClickAble(driver, AttendPageUI.BUTTON_SEARCH);
		clickToElement(driver, AttendPageUI.BUTTON_SEARCH);
		return HappysPageGeneratorManager.getAttendPage(driver);
		
	}
	public UserAttendPageObject checkTo_attend() {
		waitForElementClickAble(driver, AttendPageUI.CHECKBOX_ATTEND);
		clickToElement(driver, AttendPageUI.CHECKBOX_ATTEND);
		return HappysPageGeneratorManager.getAttendPage(driver);
		
	}
	public UserAttendPageObject checkTo_wave() {
		waitForElementClickAble(driver, AttendPageUI.CHECKBOX_WAVE);
		checkToCheckBox(driver, AttendPageUI.CHECKBOX_WAVE);
		return HappysPageGeneratorManager.getAttendPage(driver);
		
	}
	public UserAttendPageObject checkTo_billing() {
		waitForElementClickAble(driver, AttendPageUI.CHECKBOX_BILLING);
		checkToCheckBox(driver, AttendPageUI.CHECKBOX_BILLING);
		return HappysPageGeneratorManager.getAttendPage(driver);
		
	}
	public UserAttendPageObject clickTo_saveAttend() {
		waitForElementClickAble(driver, AttendPageUI.SAVE_ATTEND);
		clickToElement(driver, AttendPageUI.SAVE_ATTEND);
		return HappysPageGeneratorManager.getAttendPage(driver);

	}
	public UserAttendPageObject scrollTo_button() {
		scrollToElement(driver, AttendPageUI.SAVE_ATTEND);
		return HappysPageGeneratorManager.getAttendPage(driver);

	}

}
