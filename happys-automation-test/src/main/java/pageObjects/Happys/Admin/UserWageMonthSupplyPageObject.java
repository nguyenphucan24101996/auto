package pageObjects.Happys.Admin;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commons.BasePage;
import pageUIs.Happys.Admin.WageMonthSupplyPageUI;

public class UserWageMonthSupplyPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;
	
	public UserWageMonthSupplyPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserWageMonthSupplyPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, WageMonthSupplyPageUI.DYMANIC_FIELD_SEARCH, field);
		sendkeyToElement(driver, WageMonthSupplyPageUI.DYMANIC_FIELD_SEARCH, value, field);
		return HappysPageGeneratorManager.getWageMonthSupplyPage(driver);
	}
	public UserWageMonthSupplyPageObject clickTo_buttonSearch() {
		waitForElementClickAble(driver, WageMonthSupplyPageUI.SEARCH_BUTTON);
		clickToElement(driver, WageMonthSupplyPageUI.SEARCH_BUTTON);
		return HappysPageGeneratorManager.getWageMonthSupplyPage(driver);
		
	}
	public UserWageMonthSupplyPageObject clickTo_checkBox() {
		waitForElementClickAble(driver, WageMonthSupplyPageUI.CHECKBOX);
		checkToCheckBox(driver, WageMonthSupplyPageUI.CHECKBOX);
		return HappysPageGeneratorManager.getWageMonthSupplyPage(driver);
		
	}
	public UserWageMonthSupplyPageObject clickTo_buttonCalculation() {
		waitForElementClickAble(driver, WageMonthSupplyPageUI.CALCULATION_WAVE_BUTTON);
		clickToElement(driver, WageMonthSupplyPageUI.CALCULATION_WAVE_BUTTON);
		return HappysPageGeneratorManager.getWageMonthSupplyPage(driver);
		
	}
	public UserWageMonthSupplyPageObject verifyTo_popupConfirm() {
		waitForElementVisible(driver, WageMonthSupplyPageUI.CALCULATION_WAVE_BUTTON);
		Assert.assertEquals(getElementText(driver,WageMonthSupplyPageUI.TEXT_COMFIRM_POPUP), "賃金計算を実行します。よろしいですか？");
		return HappysPageGeneratorManager.getWageMonthSupplyPage(driver);

	}
	public UserWageMonthSupplyPageObject clickTo_buttonOk() {
		waitForElementClickAble(driver, WageMonthSupplyPageUI.OK_BUTTON);
		clickToElement(driver, WageMonthSupplyPageUI.OK_BUTTON);
		return HappysPageGeneratorManager.getWageMonthSupplyPage(driver);
	}
	
	public UserWageMonthSupplyPageObject verifyTo_alertSuccess() {
		waitForAlertPresence(driver);
		Assert.assertEquals(getAlertText(driver), "賃金計算が完了しました");
		acceptAlert(driver);
		return HappysPageGeneratorManager.getWageMonthSupplyPage(driver);
	}

}
