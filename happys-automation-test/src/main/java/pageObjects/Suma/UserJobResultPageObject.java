package pageObjects.Suma;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageUIs.Sumajob.JobResultPageUI;


public class UserJobResultPageObject extends BasePage {
    private WebDriver driver;
    private WebDriverWait explicitWait;


    public UserJobResultPageObject(WebDriver driver) {
        this.driver = driver;

    }

    public UserJobResultPageObject clickToDynamicButton(String field) {
        waitForElementClickAble(driver, JobResultPageUI.DYNAMIC_BUTTON, field);
        clickToElement(driver, JobResultPageUI.DYNAMIC_BUTTON, field);
        return SumaPageGeneratorManager.getJobResultPage(driver);
    }

    public UserJobResultPageObject clickToCheckBox() {
//        waitForElementClickAble(driver, JobResultPageUI.CHECKBOX);
        clickToElement(driver, JobResultPageUI.CHECKBOX);
        return SumaPageGeneratorManager.getJobResultPage(driver);
    }
    public UserJobResultPageObject scrollToCheckBox() {
        scrollToElement(driver, JobResultPageUI.CHECKBOX);
        return SumaPageGeneratorManager.getJobResultPage(driver);
    }


}


	
