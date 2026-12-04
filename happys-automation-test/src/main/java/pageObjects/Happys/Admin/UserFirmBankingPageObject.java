package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;

import commons.BasePage;
import pageUIs.Happys.Admin.FirmBankingPageUI;

public class UserFirmBankingPageObject extends BasePage{
	private WebDriver driver;
	
	
	public UserFirmBankingPageObject (WebDriver driver) {
		this.driver = driver;

	}
	public UserFirmBankingPageObject sendkeyTo_staffField(String field, String value) {
		waitForElementVisible(driver, FirmBankingPageUI.DYMANIC_FIELD_SEARCH,field);
		sendkeyToElement(driver, FirmBankingPageUI.DYMANIC_FIELD_SEARCH,value,field);
		return HappysPageGeneratorManager.getFirmBankingPage(driver);
	}
	public UserFirmBankingPageObject clickTo_buttonSearch() {
		waitForElementClickAble(driver, FirmBankingPageUI.SEARCH_BUTTON);
		clickToElement(driver, FirmBankingPageUI.SEARCH_BUTTON);
		return HappysPageGeneratorManager.getFirmBankingPage(driver);
	}
	
	public UserFirmBankingPageObject checkTo_checkBox(String staffid) {
		waitForElementClickAble(driver, FirmBankingPageUI.CHECKBOX,staffid);
		checkToCheckBox(driver, FirmBankingPageUI.CHECKBOX,staffid);
		return HappysPageGeneratorManager.getFirmBankingPage(driver);
	}
	public UserFirmBankingPageObject clickTo_fbButton() {
		waitForElementClickAble(driver, FirmBankingPageUI.CREATE_FB_BUTTON);
		checkToCheckBox(driver, FirmBankingPageUI.CREATE_FB_BUTTON);
		return HappysPageGeneratorManager.getFirmBankingPage(driver);
	}
	
	public UserFirmBankingPageObject sendkeyTo_transferDate() {
		waitForElementClickAble(driver, FirmBankingPageUI.TRANSFER_DATE);
		checkToCheckBox(driver, FirmBankingPageUI.TRANSFER_DATE);
		return HappysPageGeneratorManager.getFirmBankingPage(driver);
	}
	public UserFirmBankingPageObject selectTo_transferType() {
		waitForElementClickAble(driver, FirmBankingPageUI.LIST_TYPE_TRANSFER);
		selectRandomTranserType(driver, FirmBankingPageUI.LIST_TYPE_TRANSFER);
		return HappysPageGeneratorManager.getFirmBankingPage(driver);
	}
	public UserFirmBankingPageObject clickTo_buttonOk() {
		waitForElementClickAble(driver, FirmBankingPageUI.BUTTON_OK);
		clickToElement(driver, FirmBankingPageUI.BUTTON_OK);
		return HappysPageGeneratorManager.getFirmBankingPage(driver);
	}
	public UserFirmBankingPageObject clickTo_transfer() {
		waitForElementClickAble(driver, FirmBankingPageUI.FIELD_TRANSFER);
		clickToElement(driver, FirmBankingPageUI.FIELD_TRANSFER);
		return HappysPageGeneratorManager.getFirmBankingPage(driver);
	}
	public String parseStaff(String staffId) {
		// Chuyển đổi chuỗi thành số nguyên
		int number = Integer.parseInt(staffId);
		// Chuyển đổi lại số nguyên thành chuỗi
		String result = String.valueOf(number);
		return result;
	}
	
	
}
