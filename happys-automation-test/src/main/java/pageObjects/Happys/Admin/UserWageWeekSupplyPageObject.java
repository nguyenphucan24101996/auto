package pageObjects.Happys.Admin;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commons.BasePage;
import pageUIs.Happys.Admin.WageWeekSupplyPageUI;

public class UserWageWeekSupplyPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;
	
	public UserWageWeekSupplyPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserWageWeekSupplyPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, WageWeekSupplyPageUI.DYMANIC_FIELD_SEARCH, field);
		sendkeyToElement(driver, WageWeekSupplyPageUI.DYMANIC_FIELD_SEARCH, value, field);
		return HappysPageGeneratorManager.getWageWeekSupplyPage(driver);
	}
	public UserWageWeekSupplyPageObject clickTo_buttonSearch() {
		waitForElementClickAble(driver, WageWeekSupplyPageUI.SEARCH_BUTTON);
		clickToElement(driver, WageWeekSupplyPageUI.SEARCH_BUTTON);
		return HappysPageGeneratorManager.getWageWeekSupplyPage(driver);
		
	}
	public UserWageWeekSupplyPageObject clickTo_checkBox() {
		waitForElementClickAble(driver, WageWeekSupplyPageUI.CHECKBOX);
		checkToCheckBox(driver, WageWeekSupplyPageUI.CHECKBOX);
		return HappysPageGeneratorManager.getWageWeekSupplyPage(driver);
		
	}
	public UserWageWeekSupplyPageObject clickTo_buttonCalculation() {
		waitForElementClickAble(driver, WageWeekSupplyPageUI.CALCULATION_WAVE_BUTTON);
		clickToElement(driver, WageWeekSupplyPageUI.CALCULATION_WAVE_BUTTON);
		return HappysPageGeneratorManager.getWageWeekSupplyPage(driver);
		
	}
	public UserWageWeekSupplyPageObject verifyTo_popupConfirm() {
		waitForElementVisible(driver, WageWeekSupplyPageUI.CALCULATION_WAVE_BUTTON);
		Assert.assertEquals(getElementText(driver,WageWeekSupplyPageUI.TEXT_COMFIRM_POPUP), "賃金計算を実行します。よろしいですか？");
		return HappysPageGeneratorManager.getWageWeekSupplyPage(driver);

	}
	public UserWageWeekSupplyPageObject clickTo_buttonOk() {
		waitForElementClickAble(driver, WageWeekSupplyPageUI.OK_BUTTON);
		clickToElement(driver, WageWeekSupplyPageUI.OK_BUTTON);
		return HappysPageGeneratorManager.getWageWeekSupplyPage(driver);
	}
	
	public UserWageWeekSupplyPageObject verifyTo_alertSuccess() {
		waitForAlertPresence(driver);
		Assert.assertEquals(getAlertText(driver), "賃金計算が完了しました");
		acceptAlert(driver);
		return HappysPageGeneratorManager.getWageWeekSupplyPage(driver);
	}

}
