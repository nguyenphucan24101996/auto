package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.BasePage;
import pageUIs.Happys.Admin.ArrangeMorningDutyPageUI;

public class UserArrangeMorningdutyPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	public UserArrangeMorningdutyPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserArrangeMorningdutyPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, ArrangeMorningDutyPageUI.DYNAMIC_PAGE_SEARCH, field);
		sendkeyToElement(driver, ArrangeMorningDutyPageUI.DYNAMIC_PAGE_SEARCH, value, field);
		return HappysPageGeneratorManager.getArrangeMorningDutyPage(driver);

	}

	public UserArrangeMorningdutyPageObject clickTo_searchButton() {
		waitForElementClickAble(driver, ArrangeMorningDutyPageUI.SEARCH_BUTTON);
		clickToElement(driver, ArrangeMorningDutyPageUI.SEARCH_BUTTON);
		return HappysPageGeneratorManager.getArrangeMorningDutyPage(driver);

	}

	public UserArrangeMorningdutyPageObject clickTo_checkBox() {
		waitForElementClickAble(driver, ArrangeMorningDutyPageUI.CHECK_BOX_ATTEND);
		clickToElementByJS(driver, ArrangeMorningDutyPageUI.CHECK_BOX_ATTEND);
		return HappysPageGeneratorManager.getArrangeMorningDutyPage(driver);
		
	}
	public UserArrangeMorningdutyPageObject clickTo_saveButton() {
		waitForElementClickAble(driver, ArrangeMorningDutyPageUI.SAVE_CHANGE);
		clickToElementByJS(driver, ArrangeMorningDutyPageUI.SAVE_CHANGE);
		return HappysPageGeneratorManager.getArrangeMorningDutyPage(driver);

	}
	public UserArrangeMorningdutyPageObject clickTo_okButton() {
		waitForElementClickAble(driver, ArrangeMorningDutyPageUI.OK_BUTTON);
		clickToElement(driver, ArrangeMorningDutyPageUI.OK_BUTTON);
		return HappysPageGeneratorManager.getArrangeMorningDutyPage(driver);

	}


}