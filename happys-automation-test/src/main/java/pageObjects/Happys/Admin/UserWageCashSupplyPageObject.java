package pageObjects.Happys.Admin;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.BasePage;
import pageUIs.Happys.Admin.WageCashSupplyPageUI;

public class UserWageCashSupplyPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;
	
	public UserWageCashSupplyPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserWageCashSupplyPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, WageCashSupplyPageUI.DYMANIC_FIELD_SEARCH, field);
		sendkeyToElement(driver, WageCashSupplyPageUI.DYMANIC_FIELD_SEARCH, value, field);
		return HappysPageGeneratorManager.getWageCashSupplyPage(driver);
	}
	public UserWageCashSupplyPageObject clickTo_buttonSearch() {
		waitForElementClickAble(driver, WageCashSupplyPageUI.SEARCH_BUTTON);
		clickToElement(driver, WageCashSupplyPageUI.SEARCH_BUTTON);
		return HappysPageGeneratorManager.getWageCashSupplyPage(driver);
	}
	
	public UserWageCashSupplyPageObject clickTo_checkBox(String value) {
		waitForElementClickAble(driver, WageCashSupplyPageUI.CHECKBOX,value);
		clickToElement(driver, WageCashSupplyPageUI.CHECKBOX,value);
		return HappysPageGeneratorManager.getWageCashSupplyPage(driver);
		
	}
	public UserWageCashSupplyPageObject clickTo_calculationButton() {
		waitForElementClickAble(driver, WageCashSupplyPageUI.WAGE_CALCULATION);
		clickToElement(driver, WageCashSupplyPageUI.WAGE_CALCULATION);
		return HappysPageGeneratorManager.getWageCashSupplyPage(driver);
		
	}
	public UserWageCashSupplyPageObject clickTo_savePopup() {
		waitForElementClickAble(driver, WageCashSupplyPageUI.SAVE);
		clickToElement(driver, WageCashSupplyPageUI.SAVE);
		return HappysPageGeneratorManager.getWageCashSupplyPage(driver);
		
	}
	
	public UserWageCashSupplyPageObject selectTo_branches(String branch) {
		waitForElementVisible(driver, WageCashSupplyPageUI.POP_UP_CONFIRM);
		selectItemInDefaultDropdown(driver, WageCashSupplyPageUI.BRANCH_SELECTBOX, branch);
		return HappysPageGeneratorManager.getWageCashSupplyPage(driver);
	}
	
	
	
}
