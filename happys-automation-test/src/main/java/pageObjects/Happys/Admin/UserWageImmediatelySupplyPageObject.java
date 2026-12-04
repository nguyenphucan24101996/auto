package pageObjects.Happys.Admin;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageUIs.Happys.Admin.WageImmediatelySupplyPageUI;

public class UserWageImmediatelySupplyPageObject extends BasePage {
    private WebDriver driver;

    public UserWageImmediatelySupplyPageObject(WebDriver driver) {
        this.driver = driver;

    }

    public UserWageImmediatelySupplyPageObject sendkeyTo_field(String field, String value) {
        waitForElementVisible(driver, WageImmediatelySupplyPageUI.DYMANIC_FIELD_SEARCH, field);
        sendkeyToElement(driver, WageImmediatelySupplyPageUI.DYMANIC_FIELD_SEARCH, value, field);
        return HappysPageGeneratorManager.getWageImmediatelySupplyPage(driver);
    }

    public UserWageImmediatelySupplyPageObject clickTo_buttonSearch() {
        waitForElementClickAble(driver, WageImmediatelySupplyPageUI.SEARCH_BUTTON);
        clickToElement(driver, WageImmediatelySupplyPageUI.SEARCH_BUTTON);
        return HappysPageGeneratorManager.getWageImmediatelySupplyPage(driver);
    }
    public UserWageImmediatelySupplyPageObject clickTo_checkBox() {
        waitForElementClickAble(driver, WageImmediatelySupplyPageUI.CHECKBOX);
        scrollToElement(driver, WageImmediatelySupplyPageUI.CHECKBOX);
        checkToCheckBox(driver, WageImmediatelySupplyPageUI.CHECKBOX);
        return HappysPageGeneratorManager.getWageImmediatelySupplyPage(driver);

    }
    public UserWageImmediatelySupplyPageObject clickTo_buttonCalculation() {
        waitForElementClickAble(driver, WageImmediatelySupplyPageUI.CALCULATION_WAVE_BUTTON);
        clickToElement(driver, WageImmediatelySupplyPageUI.CALCULATION_WAVE_BUTTON);
        return HappysPageGeneratorManager.getWageImmediatelySupplyPage(driver);

    }
    public UserWageImmediatelySupplyPageObject verifyTo_popupConfirm() {
        waitForElementVisible(driver, WageImmediatelySupplyPageUI.CALCULATION_WAVE_BUTTON);
        Assert.assertEquals(getElementText(driver,WageImmediatelySupplyPageUI.TEXT_COMFIRM_POPUP), "賃金計算を実行します。よろしいですか？");
        return HappysPageGeneratorManager.getWageImmediatelySupplyPage(driver);

    }

    public UserWageImmediatelySupplyPageObject clickTo_buttonOk() {
        waitForElementClickAble(driver, WageImmediatelySupplyPageUI.OK_BUTTON);
        clickToElementByJS(driver, WageImmediatelySupplyPageUI.OK_BUTTON);
        return HappysPageGeneratorManager.getWageImmediatelySupplyPage(driver);
    }
    public UserWageImmediatelySupplyPageObject verifyTo_alertSuccess() {
        waitForAlertPresence(driver);
        Assert.assertEquals(getAlertText(driver), "賃金計算が完了しました");
        acceptAlert(driver);
        return HappysPageGeneratorManager.getWageImmediatelySupplyPage(driver);
    }


}
