package pageObjects.Suma;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.BasePage;
import pageUIs.Sumajob.StaffPageUI;


public class UserStaffPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	
	public UserStaffPageObject (WebDriver driver) {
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

	}

	
