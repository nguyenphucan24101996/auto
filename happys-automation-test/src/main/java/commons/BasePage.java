package commons;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.Happys.Admin.HappysPageGeneratorManager;
import pageObjects.Happys.Admin.UserJudgePageObject;
import pageUIs.Happys.Admin.BasePageUI;

public class BasePage {
	WebDriver driver;
	public static BasePage getBasePageObject() {
		return new BasePage();


	}

	public void openPageUrl(WebDriver driver, String pageUrl) {
		driver.get(pageUrl);
	}

	public String getPageTitle(WebDriver driver) {
		return driver.getTitle();
	}

	public String getPageUrl(WebDriver driver) {
		return driver.getCurrentUrl();
	}

	public String getPageSource(WebDriver driver) {
		return driver.getPageSource();

	}

	public void backToPage(WebDriver driver) {
		driver.navigate().back();

	}

	public void forwartToPage(WebDriver driver) {
		driver.navigate().forward();
	}

	public void refreshCurrnetPage(WebDriver driver) {
		driver.navigate().refresh();
	}

	public Alert waitForAlertPresence(WebDriver driver) {
		WebDriverWait exlicitWait = new WebDriverWait(driver, longTimeout);
		return exlicitWait.until(ExpectedConditions.alertIsPresent());
	}

	public void acceptAlert(WebDriver driver) {
		waitForAlertPresence(driver).accept();
	}

	public void cancelAlert(WebDriver driver) {
		waitForAlertPresence(driver).dismiss();
	}

	public String getAlertText(WebDriver driver) {
		return waitForAlertPresence(driver).getText();

	}

	public void sendkeyToAlert(WebDriver driver, String textValue) {
		waitForAlertPresence(driver).sendKeys(textValue);
	}

	public void switchToWindowByID(WebDriver driver, String parentID) {
		Set<String> allWindows = driver.getWindowHandles();
		for (String runWindow : allWindows) {
			if (!runWindow.equals(parentID)) {
				driver.switchTo().window(runWindow);
				break;
			}
		}
	}

	public void switchToWindowByTitle(WebDriver driver, String title) {
		Set<String> allWindows = driver.getWindowHandles();
		for (String runWindows : allWindows) {
			driver.switchTo().window(runWindows);
			String currentWin = driver.getTitle();
			if (currentWin.equals(title)) {
				break;
			}
		}
	}

	public void closeAllWindowsWithoutParent(WebDriver driver, String parentID) {
		Set<String> allWindows = driver.getWindowHandles();
		for (String runWindows : allWindows) {
			if (!runWindows.equals(parentID)) {
				driver.switchTo().window(runWindows);
				driver.close();
			}
		}
		driver.switchTo().window(parentID);
	}

	public void swtichPageOldTab(WebDriver driver, String parentID) {
		Set<String> allWindows = driver.getWindowHandles();
		for (String runWindows : allWindows) {
			if (runWindows.equals(parentID)) {
				driver.switchTo().window(runWindows);
				driver.close();
			}
		}
		driver.switchTo().window(parentID);
	}
	public void switchOldTab(WebDriver driver) {
		Set<String> allTabs = driver.getWindowHandles();
		// Đóng tab hiện tại (tab số 2)
		driver.close();

		// Chuyển về tab trước đó (tab số 1)
		for (String tab : allTabs) {
			driver.switchTo().window(tab);
			break; // Chỉ cần chuyển về tab đầu tiên trong danh sách (tab trước đó)
		}

	}

	private By getByLocator(String locatorType) {
		By by = null;
		if (locatorType.startsWith("id=") || locatorType.startsWith("ID=") || locatorType.startsWith("ID=")) {
			by = By.id(locatorType.substring(3));
		} else if (locatorType.startsWith("class=") || locatorType.startsWith("CLASS=")
				|| locatorType.startsWith("Class=")) {
			by = By.className(locatorType.substring(6));
		} else if (locatorType.startsWith("name=") || locatorType.startsWith("NAME=")
				|| locatorType.startsWith("Name=")) {
			by = By.name(locatorType.substring(5));
		} else if (locatorType.startsWith("css=") || locatorType.startsWith("CSS=") || locatorType.startsWith("Css=")) {
			by = By.cssSelector(locatorType.substring(4));
		} else if (locatorType.startsWith("xpath=") || locatorType.startsWith("XPATH=")
				|| locatorType.startsWith("Xpath=")) {
			by = By.xpath(locatorType.substring(6));
		} else {
			throw new RuntimeException("Locator type isn't support");
		}
		return by;
	}

	private String getDynamicXpath(String locatorType, String... values) {
		if (locatorType.startsWith("xpath=") || locatorType.startsWith("=XPATH") || locatorType.startsWith("Xpath=")) {

			locatorType = String.format(locatorType, (Object[]) values);
		}
		return locatorType;
	}

	public WebElement getWebElement(WebDriver driver, String locatorType) {
		return driver.findElement(getByLocator(locatorType));
	}

	public WebElement getWebElement1(WebDriver driver, String locatorType, String... values) {
		return driver.findElement(By.xpath(getDynamicXpath(locatorType, values)));
	}

	public List<WebElement> getListWebElement(WebDriver driver, String locatorType) {
		return driver.findElements(getByLocator(locatorType));
	}

	public void clickToElement(WebDriver driver, String locatorType) {
		getWebElement(driver, locatorType).click();
	}

	public void clickToElement(WebDriver driver, String locatorType, String... dynamicValues) {
		getWebElement(driver, getDynamicXpath(locatorType, dynamicValues)).click();
	}

	public void sendkeyToElement(WebDriver driver, String locatorType, String value) {
		WebElement element = getWebElement(driver, locatorType);
		element.clear();
		element.sendKeys(value);
	}

	public void selectItemInDefaultDropdown(WebDriver driver, String locatorType, String itemText) {
		Select select = new Select(getWebElement(driver, locatorType));
		select.selectByVisibleText(itemText);
	}

	public void selectItemInDefaultDropdown(WebDriver driver, String locatorType, String itemText,
											String dymanicValues) {
		Select select = new Select(getWebElement(driver, getDynamicXpath(locatorType, dymanicValues)));
		select.selectByVisibleText(itemText);
	}

	public String getFirstSelectedItemInDefaultDropdown(WebDriver driver, String locatorType) {
		Select select = new Select(getWebElement(driver, locatorType));
		return select.getFirstSelectedOption().getText();
	}

	public boolean isDropdownMultiple(WebDriver driver, String locatorType) {
		Select select = new Select(getWebElement(driver, locatorType));
		return select.isMultiple();
	}

	public void selectItemInCustomDropdown(WebDriver driver, String parentLocator, String childItemLocator,
										   String expectedItem) {
		getWebElement(driver, parentLocator).click();
		sleepInSecond(3);
		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		// explicitWait = new WebDriverWait(driver, longTimeout);
		List<WebElement> allItems = explicitWait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(getByLocator(childItemLocator)));

		for (WebElement item : allItems) {
			if (item.getText().trim().equals(expectedItem)) {
				JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
				jsExecutor.executeScript("arguments[0].scrollIntoView(true);", item);
				sleepInSecond(1);

				item.click();
				sleepInSecond(1);
				break;
			}
		}
	}

	public void sleepInSecond(long timeoutInsecond) {
		try {
			Thread.sleep(timeoutInsecond * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public String getAttreibuteValue(WebDriver driver, String locatorType, String attributname) {
		return getWebElement(driver, locatorType).getAttribute(attributname);
	}

	public String getElementText(WebDriver driver, String locatorType) {
		return getWebElement(driver, locatorType).getText();
	}

	public String getElementText(WebDriver driver, String locatorType, String... dynamicValues) {
		return getWebElement(driver, getDynamicXpath(locatorType, dynamicValues)).getText();
	}

	public String getlementCssValue(WebDriver driver, String locatorType, String propertyName) {
		return getWebElement(driver, locatorType).getCssValue(propertyName);
	}

	public String convertRgbaToHexa(String rgaValue) {
		return Color.fromString(convertRgbaToHexa(rgaValue)).asHex();

	}

	public int getelementSize(WebDriver driver, String locator) {
		return getListWebElement(driver, locator).size();
	}

	public int getelementSize(WebDriver driver, String locator, String... dynamicValues) {
		return getListWebElement(driver, getDynamicXpath(locator, dynamicValues)).size();
	}

	public void checkToDefaultCheckboxRadio(WebDriver driver, String locatorType) {
		WebElement element = getWebElement(driver, locatorType);
		if (!element.isSelected()) {
			element.click();
		}
	}

	public void uncheckToDefaultCheckboxRadio(WebDriver driver, String locatorType) {
		WebElement element = getWebElement(driver, locatorType);
		if (element.isSelected()) {
			element.click();
		}
	}

	public void checkToCheckBox(WebDriver driver, String locatorType) {
		WebElement element = getWebElement(driver, locatorType);
		if (!element.isSelected()) {
			element.click();
		} else {
			// If already checked, you can perform other actions or simply print a message
		}
	}

	public void checkToCheckBox(WebDriver driver, String locatorType, String... dynamicValues) {
		WebElement element = getWebElement(driver, getDynamicXpath(locatorType, dynamicValues));
		if (!element.isSelected()) {
			element.click();
		} else {
		}
	}

	public boolean isElementDisplayed(WebDriver driver, String locatorType) {

		return getWebElement(driver, locatorType).isDisplayed();
	}

	public boolean isElementDisplayed(WebDriver driver, String locatorType, String... dynamicValues) {

		return getWebElement(driver, getDynamicXpath(locatorType, dynamicValues)).isDisplayed();
	}

	public boolean isElemenEnabled(WebDriver driver, String locatorType) {
		return getWebElement(driver, locatorType).isEnabled();
	}

	public boolean isElementSelected(WebDriver driver, String locatorType) {
		return getWebElement(driver, locatorType).isSelected();
	}

	public void switchToFrameIframe(WebDriver driver, String locatorType) {
		driver.switchTo().frame(getWebElement(driver, locatorType));

	}

	public void switchToDefaultContent(WebDriver driver, String locatorType) {
		driver.switchTo().defaultContent();
	}

	public void hoverMouseToElement(WebDriver driver, String locatorType) {
		Actions action = new Actions(driver);
		action.moveToElement(getWebElement(driver, locatorType)).perform();
		;
	}

	public void scrollToBottomPage(WebDriver driver) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}

	public void highlightElement(WebDriver driver, String locator) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		WebElement element = getWebElement(driver, locator);
		String originalStyle = element.getAttribute("style");
		jsExecutor.executeScript("arguments[0].setAttribute(arguments[1], arguments[2])", element, "style",
				"border: 2px solid red; border-style: dashed;");
		sleepInSecond(1);
		jsExecutor.executeScript("arguments[0].setAttribute(arguments[1], arguments[2])", element, "style",
				originalStyle);
	}

	public void clickToElementByJS(WebDriver driver, String locatorType) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].click();", getWebElement(driver, locatorType));
	}

	public void clickToElementByJS(WebDriver driver, String locatorType, String... dynamicValues) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].click();",
				getWebElement(driver, getDynamicXpath(locatorType, dynamicValues)));
	}

	public void scrollToElement(WebDriver driver, String locatorType) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView(true);", getWebElement(driver, locatorType));
	}

	public void scrollToElement(WebDriver driver, String locatorType, String... dynamicValues) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].scrollIntoView(true);", getWebElement(driver, locatorType));
	}

	public void removeAttributeInDOM(WebDriver driver, String locatorType, String attributeRemove) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].removeAttribute('" + attributeRemove + "');",
				getWebElement(driver, locatorType));
	}

	public boolean areJQueryAndJSLoadedSuccess(WebDriver driver) {

		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

		ExpectedCondition<Boolean> jQueryLoad = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
				try {
					return ((Long) jsExecutor.executeScript("return jQuery.active") == 0);
				} catch (Exception e) {
					return true;
				}
			}
		};

		ExpectedCondition<Boolean> jsLoad = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
				return jsExecutor.executeScript("return document.readyState").toString().equals("complete");
			}
		};

		return explicitWait.until(jQueryLoad) && explicitWait.until(jsLoad);
	}

	public String getElementValidationMessage(WebDriver driver, String locatorType) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		return (String) jsExecutor.executeScript("return arguments[0].validationMessage;",
				getWebElement(driver, locatorType));
	}

	public boolean isImageLoaded(WebDriver driver, String locatorType) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		boolean status = (boolean) jsExecutor.executeScript(
				"return arguments[0].complete && typeof arguments[0].naturalWidth != \"undefined\" && arguments[0].naturalWidth > 0",
				getWebElement(driver, locatorType));
		if (status) {
			return true;
		} else {
			return false;
		}
	}

	public WebElement waitForElementVisible(WebDriver driver, String locatorType) {
		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		return explicitWait.until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locatorType)));
	}

	public WebElement waitForElementVisible(WebDriver driver, String locatorType, String... dynamicValues) {
		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		return explicitWait.until(ExpectedConditions
				.visibilityOfElementLocated(getByLocator(getDynamicXpath(locatorType, dynamicValues))));
	}

	public void sendkeyToElement(WebDriver driver, String locatorType, String value, String... dynamicValues) {
		WebElement element = getWebElement(driver, getDynamicXpath(locatorType, dynamicValues));
		element.clear();
		element.sendKeys(value);
	}

	public WebElement waitForElementClickAble(WebDriver driver, String locatorType) {
		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		return explicitWait.until(ExpectedConditions.elementToBeClickable(getByLocator(locatorType)));
	}

	public WebElement waitForElementClickAble(WebDriver driver, String locatorType, String... dynamicValues) {
		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		return explicitWait.until(
				ExpectedConditions.elementToBeClickable(getByLocator(getDynamicXpath(locatorType, dynamicValues))));
	}

	public boolean waitForElementInvisible(WebDriver driver, String locatorType) {

		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		return explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(locatorType)));
	}

	public boolean waitForElementInvisible(WebDriver driver, String locatorType, String... dynamicValues) {

		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		return explicitWait.until(ExpectedConditions
				.invisibilityOfElementLocated(getByLocator(getDynamicXpath(locatorType, dynamicValues))));
	}

	public void waitForAllElementInvisible(WebDriver driver, String locatorType) {
		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		explicitWait.until(ExpectedConditions.elementToBeClickable(getByLocator(locatorType)));
	}

	public void waitForAllElementInvisible(WebDriver driver, String locatorType, String... dynamicValues) {
		WebDriverWait explicitWait = new WebDriverWait(driver, longTimeout);
		explicitWait.until(
				ExpectedConditions.elementToBeClickable(getByLocator(getDynamicXpath(locatorType, dynamicValues))));
	}

	public void selectRandomStatusOrder(WebDriver driver, String locatorType, String value) {
		List<WebElement> listItems = driver.findElements(By.cssSelector(locatorType));

		// Lấy giá trị hiện tại của thẻ <li>
		String currentValue = listItems.stream().filter(WebElement::isSelected).findFirst().orElse(null).getText();

		// Loại bỏ giá trị hiện tại và các giá trị đã được chỉ định
		List<WebElement> options = listItems.stream()
				.filter(item -> !item.getText().equals(currentValue) && !value.contains(item.getText()))
				.collect(Collectors.toList());

		if (!options.isEmpty()) {
			// Chọn một thẻ ngẫu nhiên từ danh sách
			WebElement randomOption = options.get(new Random().nextInt(options.size()));
			String newValue = randomOption.getText();

			// Chọn giá trị mới
			randomOption.click();
			System.out.println("Đã chọn giá trị mới: " + newValue);
		} else {
			System.out.println("Không có giá trị mới để chọn.");
			// Hoặc bạn có thể ném một exception tùy thuộc vào yêu cầu của bạn
		}
//        WebElement dropdownElement = getWebElement(driver, locatorType);
//        // Tạo đối tượng Select
//        Select dropdown = new Select(dropdownElement);
//        // Lấy giá trị hiện tại của dropdown
//        String currentValue = dropdown.getFirstSelectedOption().getText();
//        // Loại bỏ giá trị hiện tại, giá trị E và giá trị B
//        List<WebElement> options = dropdown.getOptions().stream()
//                .filter(option -> !option.getText().equals(currentValue) && !option.getText().contains(option.getText()))
//                .collect(Collectors.toList());
//        if (!options.isEmpty()) {
//            // Chọn một giá trị ngẫu nhiên từ danh sách C, D
//            WebElement randomOption = options.get(new Random().nextInt(options.size()));
//            String newValue = randomOption.getText();
//            // Chọn giá trị mới
//            randomOption.click();
//            System.out.println("Đã chọn giá trị mới: " + newValue);
//        } else {
//            System.out.println("Không có giá trị C, D để chọn.");
//        }
	}

	// Level_09_Dynamic_locator

//	public BasePage openPagesAtMyAccountByName(WebDriver driver, String pageName) {
//		waitForElementClickAble(driver, BasePageUI.DYNAMIC_PAGE_AT_MY_ACCOUNT_AREA, pageName);
//		clickToElement(driver, BasePageUI.DYNAMIC_PAGE_AT_MY_ACCOUNT_AREA, pageName);
//		switch (pageName) {
//		case "Customer info":
//			return PageGeneratorManager.getUserCustomerPage(driver);
//		case "Addresses":
//			return PageGeneratorManager.getUserAddressPage(driver);
//		case "My product reviews":
//			return PageGeneratorManager.getUserMyproductReviewPage(driver);
//		case "Reward points":
//			return PageGeneratorManager.getUserRewardPointPage(driver);
//		default:
//			throw new RuntimeException("Invalid page name at My account area.");
//		}
//
//	}

	// Level_07_Switch_Page
	public UserJudgePageObject openJudgePage(WebDriver driver) {
		waitForElementVisible(driver, BasePageUI.BUTTON_MENU);
		clickToElement(driver, BasePageUI.BUTTON_MENU);
		waitForElementVisible(driver, BasePageUI.WEB_MENU);
		clickToElement(driver, BasePageUI.WEB_MENU);
		waitForElementVisible(driver, BasePageUI.JUDGE_LINK);
		clickToElement(driver, BasePageUI.JUDGE_LINK);
		return HappysPageGeneratorManager.getJudgePage(driver);

	}

	public void acceptMultiAlter(WebDriver driver) {
		while (true) {
			try {
				waitForAlertPresence(driver);
				Alert alert = driver.switchTo().alert();
				alert.accept();
			} catch (Exception e) {
				break;
			}
		}
	}

	public void selectRandomStatusOrder(WebDriver driver, String locatorType) {
		WebElement dropdownElement = getWebElement(driver, locatorType);
		// Tạo đối tượng Select
		Select dropdown = new Select(dropdownElement);
		// Lấy giá trị hiện tại của dropdown
		String currentValue = dropdown.getFirstSelectedOption().getText();
		// Loại bỏ giá trị hiện tại, giá trị E và giá trị B
		List<WebElement> options = dropdown.getOptions().stream()
				.filter(option -> !option.getText().equals(currentValue) && !option.getText().equals("未設定")
						&& !option.getText().equals("非公開（スポット）") && !option.getText().equals("非公開（レギュラー）")
						&& !option.getText().equals("公開（プレミアム）") && !option.getText().equals("非公開（プレミアム）")
						&& !option.getText().equals("非公開（その他）"))
				.collect(Collectors.toList());
		if (!options.isEmpty()) {
			// Chọn một giá trị ngẫu nhiên từ danh sách C, D
			WebElement randomOption = options.get(new Random().nextInt(options.size()));
			String newValue = randomOption.getText();
			// Chọn giá trị mới
			randomOption.click();

		} else {

		}
	}

	public void selectRandomStatusOrder1(WebDriver driver, String locatorType) {
		WebElement dropdownElement = getWebElement(driver, locatorType);
		// Tạo đối tượng Select
		Select dropdown = new Select(dropdownElement);
		// Lấy giá trị hiện tại của dropdown
		String currentValue = dropdown.getFirstSelectedOption().getText();
		// Loại bỏ giá trị hiện tại, giá trị E và giá trị B
		List<WebElement> options = dropdown.getOptions().stream()
				.filter(option -> !option.getText().equals(currentValue) && !option.getText().equals("未設定")
						&& !option.getText().equals("公開(スポット）") && !option.getText().equals("公開（プレミアム）")
						&& !option.getText().equals("非公開（プレミアム）") && !option.getText().equals("非公開（その他）"))
				.collect(Collectors.toList());
		if (!options.isEmpty()) {
			// Chọn một giá trị ngẫu nhiên từ danh sách C, D
			WebElement randomOption = options.get(new Random().nextInt(options.size()));
			String newValue = randomOption.getText();
			// Chọn giá trị mới
			randomOption.click();

		} else {

		}
	}
		public void selectRandomStatusOrder2(WebDriver driver, String locatorType) {
		WebElement dropdownElement = getWebElement(driver, locatorType);
		// Tạo đối tượng Select
		Select dropdown = new Select(dropdownElement);
		// Lấy giá trị hiện tại của dropdown
			List<WebElement> options = dropdown.getOptions().stream()
					.filter(option -> option.getText().equals("非公開（スポット）"))
					.collect(Collectors.toList());
			if (!options.isEmpty()) {
				// Nếu tìm thấy giá trị mong muốn, chọn ngẫu nhiên một trong số chúng
				WebElement randomOption = options.get(new Random().nextInt(options.size()));
				String newValue = randomOption.getText();
				// Kích hoạt giá trị mới
				randomOption.click();

		} else {

		}
	}
	public void selectRandomTranserType(WebDriver driver, String locatorType) {
		WebElement dropdownElement = getWebElement(driver, locatorType);
		// Tạo đối tượng Select
		Select dropdown = new Select(dropdownElement);
		// Lấy giá trị hiện tại của dropdown
		String currentValue = dropdown.getFirstSelectedOption().getText();
		// Loại bỏ giá trị hiện tại, giá trị E và giá trị B
		List<WebElement> options = dropdown.getOptions().stream()
				.filter(option -> !option.getText().equals(currentValue) && !option.getText().equals("選択してください")).collect(Collectors.toList());
		if (!options.isEmpty()) {
			// Chọn một giá trị ngẫu nhiên từ danh sách C, D
			WebElement randomOption = options.get(new Random().nextInt(options.size()));
			String newValue = randomOption.getText();
			// Chọn giá trị mới
			randomOption.click();
			System.out.println(randomOption.getText());

		} else {

		}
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

	public void selectRandomitemdropdown(WebDriver driver, String locatorType) {
		Select objSel = new Select(getWebElement(driver, locatorType));
		List<WebElement> webList = objSel.getOptions();
		int Icnt = webList.size();
		System.out.println(Icnt);
		for (int e = 1; e < 5; e++) {
			// Using Random class to generate random values
			Random r = new Random();
			int rnum = r.nextInt(Icnt);
			// Selecting value from DropDownList
			objSel.selectByIndex(rnum);
		}

	}

	public void CtrlAAndRemoveSendskey(WebDriver driver, String locatorType, String value) {
		WebElement element = getWebElement(driver, locatorType);
		element.sendKeys(Keys.CONTROL, "a");
		element.sendKeys(Keys.BACK_SPACE);
		element.sendKeys(value);
	}

	public void CtrlAAndRemoveSendskey(WebDriver driver, String locatorType, String value, String... dynamicValues) {
		WebElement element = getWebElement(driver, getDynamicXpath(locatorType, dynamicValues));
		element.sendKeys(Keys.CONTROL, "a");
		element.sendKeys(Keys.BACK_SPACE);
		element.sendKeys(value);
	}

	public void sendKeyEnter(WebDriver driver, String locatorType , String... dynamicValues){
		WebElement element = getWebElement(driver, getDynamicXpath(locatorType, dynamicValues));
		element.sendKeys(Keys.ENTER);
	}

	public void checkTo_downloadFileCSV() throws Exception {
		try {
			Thread.sleep(5);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		String downloadFolderPath = "C:\\Users\\Admin\\Downloads";

		File downloadFolder = new File(downloadFolderPath);
		File[] files = downloadFolder.listFiles();

		Arrays.sort(files, Comparator.comparingLong(File::lastModified).reversed());

		String downloadedFileName = files[0].getName();

		if (downloadedFileName.endsWith(".csv")) {
			System.out.println("File name is : " + downloadedFileName);
		} else {
			throw new Exception("File not correct format");
			//System.out.println("File not correct format");
		}
	}

	public void checkTo_downloadFileTxt() throws Exception {
		try {
			Thread.sleep(2);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		String downloadFolderPath = "C:\\Users\\Admin\\Downloads";

		File downloadFolder = new File(downloadFolderPath);
		File[] files = downloadFolder.listFiles();

		Arrays.sort(files, Comparator.comparingLong(File::lastModified).reversed());

		String downloadedFileName = files[0].getName();

		if (downloadedFileName.endsWith(".txt")) {
			System.out.println("File name is : " + downloadedFileName);
		} else {
			throw new Exception("File not correct format");
			//System.out.println("File not correct format");
		}

	}

	public void checkTo_downloadFileXlxs() throws Exception {
		try {
			Thread.sleep(2);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		String downloadFolderPath = "C:\\Users\\Admin\\Downloads";

		File downloadFolder = new File(downloadFolderPath);
		File[] files = downloadFolder.listFiles();

		Arrays.sort(files, Comparator.comparingLong(File::lastModified).reversed());

		String downloadedFileName = files[0].getName();

		if (downloadedFileName.endsWith(".xlsx")) {
			System.out.println("File name is : " + downloadedFileName);
		} else {
			throw new Exception("File not correct format");
			//System.out.println("File not correct format");
		}

	}
	public void waitForPageLoaded() {
		// wait for jQuery to loaded
		ExpectedCondition<Boolean> jQueryLoad = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
				try {
					return ((Long) ((JavascriptExecutor) driver).executeScript("return jQuery.active") == 0);
				} catch (Exception e) {
					return true;
				}
			}
		};

		// wait for Javascript to loaded
		ExpectedCondition<Boolean> jsLoad = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
				return ((JavascriptExecutor) driver).executeScript("return document.readyState")
						.toString().equals("complete");
			}
		};
		try {
			WebDriverWait wait = new WebDriverWait(driver, longTimeout);
			wait.until(jQueryLoad);
			wait.until(jsLoad);
		} catch (Throwable error) {
			error.getMessage();
		}
	}

	private long shortTimeout = 25;
	private long longTimeout = 25;
}
