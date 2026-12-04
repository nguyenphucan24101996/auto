package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.BasePage;
import pageUIs.Happys.Admin.HomePageUI;

public class UserHomePageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	
	public UserHomePageObject (WebDriver driver) {
	this.driver = driver;

}	
	public UserHomePageObject clickToMenu() {
		waitForElementClickAble(driver, HomePageUI.STAFF_MENU);
		clickToElement(driver, HomePageUI.STAFF_MENU);
		return HappysPageGeneratorManager.getHomePage(driver);
		
	}
	
	public UserHomePageObject clickToInterView() {
		waitForElementClickAble(driver, HomePageUI.INTERVIEW_LINK);
		clickToElement(driver, HomePageUI.INTERVIEW_LINK);
		return HappysPageGeneratorManager.getHomePage(driver);

	}
	public UserHomePageObject clickIconclosedebug() {
		waitForElementClickAble(driver, HomePageUI.ICON_DEBUG);
		clickToElement(driver, HomePageUI.ICON_DEBUG);
		return HappysPageGeneratorManager.getHomePage(driver);

	}
	
	
}