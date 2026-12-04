package pageObjects.Happys.Admin;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.*;
import pageUIs.Happys.Admin.StaffPageUI;

public class UserStaffPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;
	public static String StaffID_Value = "";

	public UserStaffPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserStaffPageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, StaffPageUI.DYMANIC_FIELD_SEARCH, field);
		sendkeyToElement(driver, StaffPageUI.DYMANIC_FIELD_SEARCH, value, field);
		return HappysPageGeneratorManager.getStaffPage(driver);
	}

	public UserStaffPageObject openLoginpageHappy() {
		openPageUrl(driver, GlobalConstants.URL_HAPPYS);
		return HappysPageGeneratorManager.getStaffPage(driver);

	}

	public UserStaffPageObject clickTo_buttonsearch() {
		waitForElementClickAble(driver, StaffPageUI.SEARCH_BUTTON);
		clickToElement(driver, StaffPageUI.SEARCH_BUTTON);
		return HappysPageGeneratorManager.getStaffPage(driver);

	}

	public UserStaffPageObject clickTo_detailstaff() {
		waitForElementClickAble(driver, StaffPageUI.DETAILS_STAFF_LINK);
		clickToElementByJS(driver, StaffPageUI.DETAILS_STAFF_LINK);
		return HappysPageGeneratorManager.getStaffPage(driver);
	}

	public UserStaffPageObject clickTo_tab(String value) {
		waitForElementClickAble(driver, StaffPageUI.DETAILS_DYMAMIC_TAB, value);
		clickToElement(driver, StaffPageUI.DETAILS_DYMAMIC_TAB, value);
		return HappysPageGeneratorManager.getStaffPage(driver);
	}

	public UserStaffPageObject changeStatus_dispatch() {
		WebElement dropdownElement = getWebElement(driver, StaffPageUI.REQUIREMENT_TYPE);
		// Tạo đối tượng Select
		Select dropdown = new Select(dropdownElement);
		// Lấy giá trị hiện tại của dropdown
		String currentValue = dropdown.getFirstSelectedOption().getText();
		// Loại bỏ giá trị hiện tại, giá trị E và giá trị B
		List<WebElement> options = dropdown.getOptions().stream()
				.filter(option -> !option.getText().equals(currentValue) && !option.getText().equals("対象外")
						&& !option.getText().equals("高齢者") && !option.getText().equals("副業者")
						&& !option.getText().equals("主たる生計者以外の者") && !option.getText().equals("不明"))
				.collect(Collectors.toList());
		if (!options.isEmpty()) {
			// Chọn một giá trị ngẫu nhiên từ danh sách C, D
			WebElement randomOption = options.get(new Random().nextInt(options.size()));
			String newValue = randomOption.getText();
			// Chọn giá trị mới
			randomOption.click();

		} else {
		System.out.println("Change status dispatch failed");
		}
		return HappysPageGeneratorManager.getStaffPage(driver);

	}

	public UserStaffPageObject clickTo_buttonSave() {
		waitForElementClickAble(driver, StaffPageUI.SAVE_OF_TAB);
		clickToElement(driver, StaffPageUI.SAVE_OF_TAB);
		return HappysPageGeneratorManager.getStaffPage(driver);
	}

	public UserStaffPageObject updateTo_dispatch() {
		return HappysPageGeneratorManager.getStaffPage(driver);

		// TODO Auto-generated method stub

	}

	public void getTo_staffid() {
		waitForElementVisible(driver, StaffPageUI.STAFF_ID_VALUE);
		StaffID_Value = getAttreibuteValue(driver, StaffPageUI.STAFF_ID_VALUE, "value");
		System.out.println("Staff ID is : " + StaffID_Value);
	}

}
