package pageObjects.Happys.Admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.BasePage;
import pageUIs.Happys.Admin.ArrangeJudgePageUI;

public class UserArrangeJudgePageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	
	public UserArrangeJudgePageObject (WebDriver driver) {
	this.driver = driver;

}	
	public UserArrangeJudgePageObject sendkeyTo_startDate(String value) {
		waitForElementVisible(driver, ArrangeJudgePageUI.START_DATE);
		sendkeyToElement(driver, ArrangeJudgePageUI.START_DATE,value);
		return HappysPageGeneratorManager.getArrangeJudgePage(driver);
		
	}
	public UserArrangeJudgePageObject sendkeyTo_endDate(String value) {
		waitForElementVisible(driver, ArrangeJudgePageUI.END_DATE);
		sendkeyToElement(driver, ArrangeJudgePageUI.END_DATE,value);
		return HappysPageGeneratorManager.getArrangeJudgePage(driver);
		
	}
	public UserArrangeJudgePageObject sendkeyTo_field(String field,String value) {
		waitForElementVisible(driver, ArrangeJudgePageUI.DYNAMIC_PAGE_SEARCH,field);
		sendkeyToElement(driver, ArrangeJudgePageUI.DYNAMIC_PAGE_SEARCH,value,field);
		return HappysPageGeneratorManager.getArrangeJudgePage(driver);
		
	}
	public UserArrangeJudgePageObject clickTo_searchButton() {
		waitForElementClickAble(driver, ArrangeJudgePageUI.SEARCH_BUTTON);
		clickToElement(driver, ArrangeJudgePageUI.SEARCH_BUTTON);
		return HappysPageGeneratorManager.getArrangeJudgePage(driver);
		
	}
	
	public UserArrangeJudgePageObject clickTo_checkbox() {
		waitForElementClickAble(driver, ArrangeJudgePageUI.CHECK_BOX_APPROVE);
		clickToElement(driver, ArrangeJudgePageUI.CHECK_BOX_APPROVE);
		return HappysPageGeneratorManager.getArrangeJudgePage(driver);
		
	}
	public UserArrangeJudgePageObject clickTo_save() {
		waitForElementInvisible(driver, ArrangeJudgePageUI.POP_UP_CONFIRM);
		waitForElementClickAble(driver, ArrangeJudgePageUI.SAVE_ARRANGE_JUDGE);
		clickToElementByJS(driver, ArrangeJudgePageUI.SAVE_ARRANGE_JUDGE);
		return HappysPageGeneratorManager.getArrangeJudgePage(driver);
		
	}
	
	
	
	
}