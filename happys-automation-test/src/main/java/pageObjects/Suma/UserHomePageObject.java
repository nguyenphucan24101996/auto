package pageObjects.Suma;

import java.util.List;

import commons.GlobalConstants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

//import datatest.BasePageData;
import commons.BasePage;
import pageUIs.Sumajob.HomePageUI;
import pageUIs.Sumajob.StaffPageUI;

public class UserHomePageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	public UserHomePageObject(WebDriver driver) {
		this.driver = driver;

	}

	public void clickToStaffLink(WebDriver driver) {
		waitForElementClickAble(driver, StaffPageUI.STAFF_LINK);
		clickToElement(driver, StaffPageUI.STAFF_LINK);
	}

	public UserHomePageObject clickTo_login() {
		waitForElementClickAble(driver, pageUIs.Sumajob.HomePageUI.LOGIN_LINK);
		clickToElement(driver, pageUIs.Sumajob.HomePageUI.LOGIN_LINK);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject select_City(String value) {
		selectItemInCustomDropdown(driver, pageUIs.Sumajob.HomePageUI.FIELD_CITY,
				pageUIs.Sumajob.HomePageUI.DROPDOWN_CITY, value);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject sendkeyTo_startDate(String value) {
		waitForElementVisible(driver, pageUIs.Sumajob.HomePageUI.SEARCH_START_DATE);
		CtrlAAndRemoveSendskey(driver, pageUIs.Sumajob.HomePageUI.SEARCH_START_DATE, value);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject sendkeyTo_searchTextbox(String value) {
		waitForElementVisible(driver, pageUIs.Sumajob.HomePageUI.TEXTBOX_SEARCH);
		CtrlAAndRemoveSendskey(driver, pageUIs.Sumajob.HomePageUI.TEXTBOX_SEARCH, value);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject sendkeyTo_endDate(String value) {
		waitForElementVisible(driver, pageUIs.Sumajob.HomePageUI.SEARCH_END_DATE);
		CtrlAAndRemoveSendskey(driver, pageUIs.Sumajob.HomePageUI.SEARCH_END_DATE, value);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject clickTo_searchButton() {
		waitForElementClickAble(driver, pageUIs.Sumajob.HomePageUI.SEARCH_BUTTON);
		clickToElement(driver, pageUIs.Sumajob.HomePageUI.SEARCH_BUTTON);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject clickTo_applyJob(String value) {
		waitForElementClickAble(driver, pageUIs.Sumajob.HomePageUI.NOTE_OF_ORDER, value);
		clickToElement(driver, pageUIs.Sumajob.HomePageUI.NOTE_OF_ORDER, value);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject clickTo_apply() {
		waitForElementClickAble(driver, pageUIs.Sumajob.HomePageUI.APPLY_BUTTON);
		clickToElement(driver, pageUIs.Sumajob.HomePageUI.APPLY_BUTTON);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject clickTo_confirmButton() {
		waitForElementClickAble(driver, pageUIs.Sumajob.HomePageUI.BUTTON_CONFIRM);
		clickToElement(driver, pageUIs.Sumajob.HomePageUI.BUTTON_CONFIRM);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject clickTo_submitButton() {
		waitForElementClickAble(driver, pageUIs.Sumajob.HomePageUI.BUTTON_SUBMIT);
		clickToElement(driver, pageUIs.Sumajob.HomePageUI.BUTTON_SUBMIT);
		return SumaPageGeneratorManager.getHomePage(driver);
	}

	public UserHomePageObject openTo_judgePage() {
		openPageUrl(driver, GlobalConstants.ARRANGE_JUDGE_LINK);
		return SumaPageGeneratorManager.getHomePage(driver);

	}
	public UserHomePageObject acceptTo_popupConfirm() {
		waitForElementVisible(driver, HomePageUI.POPUP_CONFIRM_NOTI);
		clickToElement(driver, HomePageUI.BUTTON_CONFIRM_NOTI);
		sleepInSecond(4);
		driver.navigate().back();
		return SumaPageGeneratorManager.getHomePage(driver);

	}


	public void test1() {
		// Khởi tạo WebDriver và mở trang web

		// Scroll đến cuối trang
		scrollToBottomPage(driver);

		// Kiểm tra button load_more có hiển thị hay không
		boolean isLoadMoreButtonVisible = driver.findElement(By.xpath("//button[text()='もっと見る']")).isDisplayed();

		// Nếu button load_more không hiển thị thì click vào button download
		if (!isLoadMoreButtonVisible) {
			clickToElement(driver, pageUIs.Sumajob.HomePageUI.NOTE_OF_ORDER, "Note124765");

			return;
		}

		// Nếu button load_more hiển thị thì xử lý vòng lặp click button load_more cho
		// đến khi tìm được button download và click
		while (!driver.findElement(By.xpath("//button[text()='もっと見る']")).isDisplayed()) {
			scrollToBottomPage(driver);
			// Click vào button load_more
			clickToElement(driver, pageUIs.Sumajob.HomePageUI.BUTTON_LOAD_MORE);
		}

		clickToElement(driver, pageUIs.Sumajob.HomePageUI.NOTE_OF_ORDER, "Note124765");

	}

	public void goToOrderDetail(String note) {
		int currentIndex = 0;
		int totalItems = 0;
		boolean isEnd = false;
		String foundItem = null;
		sleepInSecond(1);

		while (!isEnd) {
			List<WebElement> offerList = getListWebElement(driver, "xpath=//span[contains(text(),'短期')]");
			totalItems = offerList.size();
			System.out.println("TotalItem: " + totalItems + "\nCurrentIndex: " + currentIndex);
			for (; currentIndex < totalItems; currentIndex++) {
				System.out.println("For Item " + currentIndex);
				String itemNoOrder = "xpath=(//p[@class='MuiTypography-root MuiTypography-body1 text-left css-na8ozb'])["
						+ (currentIndex + 1) + "]";
				sleepInSecond(1);
				scrollToElement(driver,
						"xpath=(//p[@class='MuiTypography-root MuiTypography-body1 text-left css-na8ozb'])["
								+ (currentIndex + 1) + "]");
				sleepInSecond(1);
				if (getElementText(driver,
						"xpath=(//p[@class='MuiTypography-root MuiTypography-body1 text-left css-na8ozb'])["
								+ (currentIndex + 1) + "]")
						.equals(note)) {
					foundItem = itemNoOrder;
					isEnd = true;
					break;
				}

				if (currentIndex < (totalItems - 1))
					continue;

				if (!getWebElement(driver, pageUIs.Sumajob.HomePageUI.BUTTON_LOAD_MORE).isDisplayed()) {
					isEnd = true;
					break;
				}
				scrollToElement(driver, pageUIs.Sumajob.HomePageUI.BUTTON_LOAD_MORE);
				clickToElement(driver, pageUIs.Sumajob.HomePageUI.BUTTON_LOAD_MORE);
				sleepInSecond(1);
			}
		}

		if (foundItem == null) {
		}

		System.out.println("itemNoOrder sumajob " + getElementText(driver, foundItem));
		clickToElementByJS(driver, pageUIs.Sumajob.HomePageUI.NOTE_OF_ORDER, note);
		sleepInSecond(1);
	}
}
