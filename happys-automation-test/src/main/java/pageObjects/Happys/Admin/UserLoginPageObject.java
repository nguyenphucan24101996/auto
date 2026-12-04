package pageObjects.Happys.Admin;

import commons.GlobalConstants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait; 
import commons.BasePage;
import pageUIs.Happys.Admin.LoginPageUI;

public class UserLoginPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	public UserLoginPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserLoginPageObject inputToIdTextbox(String id) {
		waitForElementVisible(driver, LoginPageUI.ID);
		sendkeyToElement(driver, LoginPageUI.ID, id);
		return HappysPageGeneratorManager.getUserLoginPage(driver);
	}

	public UserLoginPageObject inputToPasswordTextBox(String password) {
		waitForElementVisible(driver, LoginPageUI.PASSWORD_TEXTBOX);
		sendkeyToElement(driver, LoginPageUI.PASSWORD_TEXTBOX, password);
		return HappysPageGeneratorManager.getUserLoginPage(driver);
	}

	public UserLoginPageObject clickToLoginButton() {
		waitForElementClickAble(driver, LoginPageUI.LOGIN_LINK);
		clickToElement(driver, LoginPageUI.LOGIN_LINK);
		return HappysPageGeneratorManager.getUserLoginPage(driver);

	}
	public UserLoginPageObject openLoginpageHappy() {
		openPageUrl(driver, GlobalConstants.URL_HAPPYS);
		return HappysPageGeneratorManager.getUserLoginPage(driver);
		
	}
	public UserLoginPageObject close_iconDebug() {
		waitForElementClickAble(driver, LoginPageUI.ICON_REMOVE_DEBUG);
		clickToElement(driver, LoginPageUI.ICON_REMOVE_DEBUG);
		return HappysPageGeneratorManager.getUserLoginPage(driver);

	}

	public UserLoginPageObject loginAsuser(String id, String password) {
		openLoginpageHappy();
		//close_iconDebug();
		inputToIdTextbox(id);
		inputToPasswordTextBox(password);
		return clickToLoginButton();
	}

}