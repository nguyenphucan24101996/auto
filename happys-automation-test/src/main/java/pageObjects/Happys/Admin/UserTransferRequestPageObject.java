package pageObjects.Happys.Admin;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageUIs.Happys.Admin.TransferRequestPageUI;

public class UserTransferRequestPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	public UserTransferRequestPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserTransferRequestPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, TransferRequestPageUI.DYMANIC_FIELD_SEARCH, field);
		sendkeyToElement(driver, TransferRequestPageUI.DYMANIC_FIELD_SEARCH, value, field);
		return HappysPageGeneratorManager.getTransferRequestPage(driver);
	}

	public UserTransferRequestPageObject clickTo_buttonSearch(){
	waitForElementClickAble(driver,TransferRequestPageUI.SEARCH_BUTTON);
	clickToElement(driver,TransferRequestPageUI.SEARCH_BUTTON);
	return HappysPageGeneratorManager.getTransferRequestPage(driver);
	}
	public UserTransferRequestPageObject clickTo_buttonCheckall(){
	waitForElementClickAble(driver,TransferRequestPageUI.CHECKBOX_ALL);
	clickToElement(driver,TransferRequestPageUI.CHECKBOX_ALL);
	return HappysPageGeneratorManager.getTransferRequestPage(driver);
	}
	public UserTransferRequestPageObject clickTo_buttonTransfer(){
	waitForElementClickAble(driver,TransferRequestPageUI.TRANSFER_BUTTON);
	clickToElement(driver,TransferRequestPageUI.TRANSFER_BUTTON);
	return HappysPageGeneratorManager.getTransferRequestPage(driver);
	}
	public UserTransferRequestPageObject verifyTo_popupConfirm() {
		Assert.assertEquals(getElementText(driver,TransferRequestPageUI.TEXT_COMFIRM_POPUP), "実行します。");
		return HappysPageGeneratorManager.getTransferRequestPage(driver);

	}
	public UserTransferRequestPageObject verifyTo_alertSuccess() {
		Assert.assertEquals(getAlertText(driver), "送金しました。");
		acceptAlert(driver);
		return HappysPageGeneratorManager.getTransferRequestPage(driver);
	}
	public UserTransferRequestPageObject clickTo_buttonOk() {
		waitForElementClickAble(driver, TransferRequestPageUI.OK_BUTTON);
		clickToElement(driver, TransferRequestPageUI.OK_BUTTON);
		return HappysPageGeneratorManager.getTransferRequestPage(driver);
	}





}
