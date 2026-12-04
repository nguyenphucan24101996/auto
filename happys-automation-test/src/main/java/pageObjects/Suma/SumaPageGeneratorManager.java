package pageObjects.Suma;

import org.openqa.selenium.WebDriver;


public class SumaPageGeneratorManager {

    public static UserRegisterPageObject getUserRegisterPage(WebDriver driver) {
        return new UserRegisterPageObject(driver);
    }

    public static UserLoginPageObject getLoginPage(WebDriver driver) {
        return new UserLoginPageObject(driver);
    }

    public static UserHomePageObject getHomePage(WebDriver driver) {
        return new UserHomePageObject(driver);
    }

    public static UserJobResultPageObject getJobResultPage(WebDriver driver) {
        return new UserJobResultPageObject(driver);
    }


}
