package pageObjects.Suma;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.BasePage;
import pageUIs.Sumajob.LoginPageUI;
import pageUIs.Sumajob.StaffPageUI;


public class UserLoginPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	
	public UserLoginPageObject (WebDriver driver) {
	this.driver = driver;

}
	
	public void clickToButtonCreate(WebDriver driver) {
		waitForElementVisible(driver, StaffPageUI.SUBMIT_BUTTON);
		clickToElement(driver, StaffPageUI.SUBMIT_BUTTON);
	}
	public void openPagingByPageNumber(String pageNumber) {
		waitForElementClickAble(driver, StaffPageUI.PAGINATION_PAGE_BY_NUMBER, pageNumber);
		clickToElement(driver, StaffPageUI.PAGINATION_PAGE_BY_NUMBER, pageNumber);
	}
	public boolean isPageNumberActived(String pageNumber) {
		waitForElementVisible(driver, StaffPageUI.PAGINATION_PAGE_ACTIVED_BY_NUMBER, pageNumber);
		return isElementDisplayed(driver, StaffPageUI.PAGINATION_PAGE_ACTIVED_BY_NUMBER, pageNumber);
		
	}
	public UserLoginPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, LoginPageUI.DYNAMIC_PAGE_UI, field);
		sendkeyToElement(driver, LoginPageUI.DYNAMIC_PAGE_UI, value,field);
		return SumaPageGeneratorManager.getLoginPage(driver);
	}
	public UserLoginPageObject clickTo_loginButton() {
		waitForElementClickAble(driver, LoginPageUI.LOGIN_BUTTON);
		clickToElement(driver, LoginPageUI.LOGIN_BUTTON);
		return SumaPageGeneratorManager.getLoginPage(driver);
	}
	
	
	

	}

	
