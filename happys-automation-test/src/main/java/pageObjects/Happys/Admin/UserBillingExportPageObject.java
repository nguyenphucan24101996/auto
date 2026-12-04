package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;

import commons.BasePage;
import pageUIs.Happys.Admin.BillingExportPageUI;

public class UserBillingExportPageObject extends BasePage{
	private WebDriver driver;
	
	
	public UserBillingExportPageObject (WebDriver driver) {
		this.driver = driver;

	}
	public UserBillingExportPageObject sendkeyTo_clientNo(String value) {
		waitForElementVisible(driver, BillingExportPageUI.CLIENT_TEXTBOX_SEARCH);
		sendkeyToElement(driver, BillingExportPageUI.CLIENT_TEXTBOX_SEARCH,value);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	
	public UserBillingExportPageObject sendkeyTo_field(String field,String value) {
		waitForElementVisible(driver, BillingExportPageUI.DYNAMIC_DATE_TEXTBOX_SEARCH, field);
		sendkeyToElement(driver, BillingExportPageUI.DYNAMIC_DATE_TEXTBOX_SEARCH,value,field);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	
	public UserBillingExportPageObject clickTo_buttonSearch() {
		waitForElementVisible(driver, BillingExportPageUI.BUTTON_SEARCH);
		clickToElement(driver, BillingExportPageUI.BUTTON_SEARCH);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	
	public UserBillingExportPageObject clickTo_checkBox() {
		waitForElementVisible(driver, BillingExportPageUI.CHECKBOX);
		clickToElement(driver, BillingExportPageUI.CHECKBOX);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	public UserBillingExportPageObject clickTo_exportFile() {
		waitForElementClickAble(driver, BillingExportPageUI.ROVISIONAL_INVOICE_OUTPUT);
		clickToElement(driver, BillingExportPageUI.ROVISIONAL_INVOICE_OUTPUT);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	public UserBillingExportPageObject clickTo_Ok() {
		waitForElementVisible(driver, BillingExportPageUI.CHECKBOX_BILL);
		clickToElement(driver, BillingExportPageUI.CHECKBOX_BILL);
		waitForElementVisible(driver, BillingExportPageUI.BUTON_OK);
		clickToElement(driver, BillingExportPageUI.BUTON_OK);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	public UserBillingExportPageObject acceptTo_alter() {
		waitForAlertPresence(driver);
		acceptMultiAlter(driver);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	
	public UserBillingExportPageObject sendkeyTo_startDate(String date) {
		waitForElementVisible(driver, BillingExportPageUI.START_DATE);
		sendkeyToElement(driver, BillingExportPageUI.START_DATE, date);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	public UserBillingExportPageObject sendkeyTo_endDate(String date) {
		waitForElementVisible(driver, BillingExportPageUI.END_DATE);
		sendkeyToElement(driver, BillingExportPageUI.END_DATE, date);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	public UserBillingExportPageObject clickTo_selectAll() {
		waitForElementClickAble(driver, BillingExportPageUI.SELECT_ALL);
		clickToElement(driver, BillingExportPageUI.SELECT_ALL);
		return HappysPageGeneratorManager.getBillingExportPage(driver);
	}
	
	
	

}
