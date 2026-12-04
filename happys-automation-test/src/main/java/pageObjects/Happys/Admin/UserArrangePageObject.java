package pageObjects.Happys.Admin;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import commons.BasePage;
import pageUIs.Happys.Admin.ArrangePageUI;

public class UserArrangePageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;
	public static String Staff_Id_Value = "";

	public UserArrangePageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserArrangePageObject sendkeyTo_field(String field, String value) {
		waitForElementVisible(driver, ArrangePageUI.DYMANIC_FIELD_SEARCH, field);
		sendkeyToElement(driver, ArrangePageUI.DYMANIC_FIELD_SEARCH, value, field);
		return HappysPageGeneratorManager.getArrangePage(driver);
	}

	public UserArrangePageObject clickTo_buttonSearch() {
		waitForElementClickAble(driver, ArrangePageUI.BUTTON_SEARCH);
		clickToElement(driver, ArrangePageUI.BUTTON_SEARCH);
		return HappysPageGeneratorManager.getArrangePage(driver);
	}

	public UserArrangePageObject clickTo_buttonArrange() {
		waitForElementClickAble(driver, ArrangePageUI.BUTTON_ARRANGE);
		clickToElement(driver, ArrangePageUI.BUTTON_ARRANGE);
		return HappysPageGeneratorManager.getArrangePage(driver);
	}

	public UserArrangePageObject sendkeyTo_textboxStaffid(String staffId) {
		waitForElementVisible(driver, ArrangePageUI.STAFF_ID_ARRANGE);
		sendkeyToElement(driver, ArrangePageUI.STAFF_ID_ARRANGE, staffId);
		return HappysPageGeneratorManager.getArrangePage(driver);
	}

	public UserArrangePageObject clickTo_buttonVerifystaff() {
		waitForElementClickAble(driver, ArrangePageUI.BUTTON_VERIFY_STAFF);
		clickToElement(driver, ArrangePageUI.BUTTON_VERIFY_STAFF);
		return HappysPageGeneratorManager.getArrangePage(driver);
	}

	public UserArrangePageObject clickTo_buttonArrange_ofpopup() {
		waitForElementClickAble(driver, ArrangePageUI.BUTTON_ARRANGE_POPUP);
		clickToElement(driver, ArrangePageUI.BUTTON_ARRANGE_POPUP);
		return HappysPageGeneratorManager.getArrangePage(driver);
	}

	public UserArrangePageObject arrangeRandomStatusOrder() {
		WebElement dropdownElement = getWebElement(driver, ArrangePageUI.STATUS_ARRANGE);
		// Tạo đối tượng Select
		Select dropdown = new Select(dropdownElement);
		// Lấy giá trị hiện tại của dropdown
		String currentValue = dropdown.getFirstSelectedOption().getText();
		// Loại bỏ giá trị hiện tại, giá trị E và giá trị B
		List<WebElement> options = dropdown.getOptions().stream()
				.filter(option -> !option.getText().equals(currentValue) && !option.getText().equals("確認中")
						&& !option.getText().equals("点呼") && !option.getText().equals("待機")
						&& !option.getText().equals("本人CXL") && !option.getText().equals("現場CXL")
						&& !option.getText().equals("現場CXL(保証あり)")&& !option.getText().equals("仮配置"))
				.collect(Collectors.toList());
		if (!options.isEmpty()) {
			// Chọn một giá trị ngẫu nhiên từ danh sách C, D
			WebElement randomOption = options.get(new Random().nextInt(options.size()));
			String newValue = randomOption.getText();
			sleepInSecond(2);
			// Chọn giá trị mới
			randomOption.click();
		} else {

		}
		return HappysPageGeneratorManager.getArrangePage(driver);

	}

	public void swtichPageMulti(WebDriver driver) {
		String windHandleCurrent = driver.getWindowHandle();
		ArrayList<String> windows = new ArrayList<String>(driver.getWindowHandles());
		for (int i = 0; i < windows.size(); i++) {
			String aWindow = windows.get(i);
			if (aWindow != windHandleCurrent) {
				driver.switchTo().window(aWindow);
			}
		}

	}

	public UserArrangePageObject acceptTo_alter() {
		acceptAlert(driver);
		return HappysPageGeneratorManager.getArrangePage(driver);
	}

}
