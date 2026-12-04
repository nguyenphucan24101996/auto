package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import commons.BasePage;
import pageUIs.Happys.Admin.AttendPageUI;
import pageUIs.Happys.Admin.BillingCalcPageUI;

public class UserBillingCalcPageObject extends BasePage {
	private WebDriver driver;

	public UserBillingCalcPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserBillingCalcPageObject sendkeyTo_clientNo(String value) {
		waitForElementVisible(driver, BillingCalcPageUI.CLIENT_TEXTBOX_SEARCH);
		sendkeyToElement(driver, BillingCalcPageUI.CLIENT_TEXTBOX_SEARCH, value);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}

	public UserBillingCalcPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, BillingCalcPageUI.DYNAMIC_DATE_TEXTBOX_SEARCH, field);
		sendkeyToElement(driver, BillingCalcPageUI.DYNAMIC_DATE_TEXTBOX_SEARCH, value, field);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}

	public UserBillingCalcPageObject clickTo_buttonSearch() {
		waitForElementVisible(driver, BillingCalcPageUI.BUTTON_SEARCH);
		clickToElement(driver, BillingCalcPageUI.BUTTON_SEARCH);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}

	public UserBillingCalcPageObject clickTo_checkBox() {
		WebElement element = getWebElement(driver, BillingCalcPageUI.CHECKBOX);
		if (element.isEnabled()) {
			element.click();
		} else {
			waitForElementClickAble(driver, BillingCalcPageUI.DETAILS_LINK);
			String currentWindowHandle = driver.getWindowHandle();
			clickToElement(driver, BillingCalcPageUI.DETAILS_LINK);
			sleepInSecond(5);
			waitForElementClickAble(driver, BillingCalcPageUI.NUMBER_OF_ATTEND);
			clickToElement(driver, BillingCalcPageUI.NUMBER_OF_ATTEND);
			sleepInSecond(25);
			swtichPageMulti(driver);
			sleepInSecond(3);
			waitForElementClickAble(driver, AttendPageUI.FOR_ALL);
			clickToElement(driver, AttendPageUI.FOR_ALL);
			sleepInSecond(25);
			waitForElementClickAble(driver, AttendPageUI.CONFIRM_FOR_ALL);
			clickToElement(driver, AttendPageUI.CONFIRM_FOR_ALL);
			sleepInSecond(3);
			clickToElement(driver, AttendPageUI.SAVE_ATTEND);
			acceptAlert(driver);
			switchOldTab(driver);
			waitForElementClickAble(driver, BillingCalcPageUI.CLOSE_POPUP_ICON);
			clickToElement(driver, BillingCalcPageUI.CLOSE_POPUP_ICON);
			clickTo_expandSearch();
			sleepInSecond(2);
			clickTo_buttonSearch();
			sleepInSecond(2);
			clickTo_checkBoxBilling();
		}
		return HappysPageGeneratorManager.getBillingCalcPage(driver);

	}

	public UserBillingCalcPageObject clickTo_exportFile() {
		waitForElementVisible(driver, BillingCalcPageUI.ROVISIONAL_INVOICE_OUTPUT);
		clickToElement(driver, BillingCalcPageUI.ROVISIONAL_INVOICE_OUTPUT);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}

	public UserBillingCalcPageObject clickTo_Ok() {
		waitForElementVisible(driver, BillingCalcPageUI.BUTON_OK);
		clickToElement(driver, BillingCalcPageUI.BUTON_OK);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}

	public UserBillingCalcPageObject acceptTo_alter() {
		waitForAlertPresence(driver);
		acceptMultiAlter(driver);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}

	public UserBillingCalcPageObject openTo_url(String url) {
		openPageUrl(driver, url);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}

	public UserBillingCalcPageObject clickTo_expandSearch() {
		waitForElementClickAble(driver, BillingCalcPageUI.EXPAND_SEARCH_CRITERIA);
		clickToElement(driver, BillingCalcPageUI.EXPAND_SEARCH_CRITERIA);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}
	public UserBillingCalcPageObject clickTo_checkBoxBilling() {
		waitForElementClickAble(driver, BillingCalcPageUI.CHECKBOX);
		clickToElement(driver, BillingCalcPageUI.CHECKBOX);
		return HappysPageGeneratorManager.getBillingCalcPage(driver);
	}

}
