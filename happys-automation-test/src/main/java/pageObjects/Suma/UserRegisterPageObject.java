package pageObjects.Suma;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;


import commons.BasePage;
import pageUIs.Sumajob.SM_LoginPageUI;

public class UserRegisterPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;

	public UserRegisterPageObject(WebDriver driver) {
		this.driver = driver;
	}

	public UserRegisterPageObject clickToSubmitbutton_1() {
		waitForElementClickAble(driver, SM_LoginPageUI.SUBMIT_BUTTON_1);
		clickToElement(driver, SM_LoginPageUI.SUBMIT_BUTTON_1);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToSubmitbutton_2() {
		waitForElementClickAble(driver, SM_LoginPageUI.SUBMIT_BUTTON_2);
		clickToElement(driver, SM_LoginPageUI.SUBMIT_BUTTON_2);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToSubmitbutton_3() {
		waitForElementClickAble(driver, SM_LoginPageUI.SUBMIT_BUTTON_3);
		clickToElement(driver, SM_LoginPageUI.SUBMIT_BUTTON_3);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public void sendkeyToDynamicElement(String headerLabel, String value) {
		waitForElementVisible(driver, SM_LoginPageUI.DYNAMIC_PAGE_AT_LINK_HOME_PAGE, headerLabel);
		sendkeyToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_AT_LINK_HOME_PAGE, value, headerLabel);
	}

	public UserRegisterPageObject selectDropDrown(String option, String listoption) {
		waitForElementClickAble(driver, SM_LoginPageUI.DROP_DOWN_1, listoption, option);
		selectItemInCustomDropdown(driver, SM_LoginPageUI.DROP_DOWN_1, option, listoption);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject scrollpage() {
		scrollToBottomPage(driver);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject sendkeyToTextBox(String value) {
		waitForElementVisible(driver, SM_LoginPageUI.CONFIRM_PWD, value);
		sendkeyToElement(driver, SM_LoginPageUI.CONFIRM_PWD, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject ClickToCity() {
		waitForElementClickAble(driver, SM_LoginPageUI.CITY);
		clickToElement(driver, SM_LoginPageUI.CITY);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}
	public UserRegisterPageObject selectDropdownGender(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_Option_1_0, value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_Option_1_0, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToDropDown_1(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.GENDER, value);
		clickToElement(driver, SM_LoginPageUI.GENDER, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject ChooseGender(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DROPDOWN_GENDER, value);
		clickToElement(driver, SM_LoginPageUI.DROPDOWN_GENDER, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject ClickToGender() {
		waitForElementClickAble(driver, SM_LoginPageUI.GENDER);
		clickToElement(driver, SM_LoginPageUI.GENDER);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject ClickToAge() {
		waitForElementClickAble(driver, SM_LoginPageUI.AGE);
		clickToElement(driver, SM_LoginPageUI.AGE);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject ChooseAGe(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DROPDOWN_AGE, value);
		clickToElement(driver, SM_LoginPageUI.DROPDOWN_AGE, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject ClickToWhere() {
		waitForElementClickAble(driver, SM_LoginPageUI.WHERE);
		clickToElement(driver, SM_LoginPageUI.WHERE);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject chooseWhere(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DROPDOWN_WHERE, value);
		clickToElement(driver, SM_LoginPageUI.DROPDOWN_WHERE, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickTobutton(String field) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_BUTTON,field);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_BUTTON,field);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject scrollPage() {
		scrollToBottomPage(driver);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject inputInforToRegistPage(String value, String name) {
		waitForElementVisible(driver, SM_LoginPageUI.DYNAMIC_PAGE_REGIST, value);
		sendkeyToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_REGIST, name, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToCreateProfile() {
		waitForElementClickAble(driver, SM_LoginPageUI.PROFILE);
		clickToElement(driver, SM_LoginPageUI.PROFILE);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToAges(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_PAGE_OFFICIAL_REGISTMENU, value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_OFFICIAL_REGISTMENU, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject clickToDropDownCareer() {
		waitForElementClickAble(driver, SM_LoginPageUI.CAREER);
		clickToElement(driver, SM_LoginPageUI.CAREER);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject Choosecareer(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_PAGE_CAREER, value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_CAREER, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToSubMit2() {
		waitForElementClickAble(driver, SM_LoginPageUI.SUBMIT_BUTTON1);
		clickToElement(driver, SM_LoginPageUI.SUBMIT_BUTTON1);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject inputInForToRegistPage2(String value, String text) {
		waitForElementVisible(driver, SM_LoginPageUI.DYNAMIC_PAGE_REGIST2, value);
		sendkeyToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_REGIST2, text, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToRelation() {
		waitForElementClickAble(driver, SM_LoginPageUI.RELATION_FIELD);
		clickToElement(driver, SM_LoginPageUI.RELATION_FIELD);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject chooseRelation(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_PAGE_RELATION, value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_RELATION, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToworkterm() {
		waitForElementClickAble(driver, SM_LoginPageUI.WORK_TERM);
		clickToElement(driver, SM_LoginPageUI.WORK_TERM);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject chooseWorkterm(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_PAGE_WORK_TERM, value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_WORK_TERM, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToworkdesired() {
		waitForElementClickAble(driver, SM_LoginPageUI.WORK_DESIRED);
		clickToElement(driver, SM_LoginPageUI.WORK_DESIRED);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject chooseWorkdesired(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_PAGE_WORK_DESIRED, value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_WORK_DESIRED, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject clickTopaymentmethod() {
		waitForElementClickAble(driver, SM_LoginPageUI.LIST_PAYMENT_METHOD);
		clickToElement(driver, SM_LoginPageUI.LIST_PAYMENT_METHOD);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject choosePaymenttype(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_PAGE_LIST_PAYMENT_METHOD, value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_LIST_PAYMENT_METHOD, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject inputInForBank(String value, String text) {
		waitForElementVisible(driver, SM_LoginPageUI.DYMANIC_PAGE_BANK_INFORMATION, value);
		sendkeyToElement(driver, SM_LoginPageUI.DYMANIC_PAGE_BANK_INFORMATION, text, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickToCheckBoxMoveCar() {
		waitForElementClickAble(driver, SM_LoginPageUI.MOVE_WORKING_CAR);
		clickToElement(driver, SM_LoginPageUI.MOVE_WORKING_CAR);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject clickTosubmitbuttom_regist2() {
		waitForElementClickAble(driver, SM_LoginPageUI.SUBMIT_BUTTON_REGIST2);
		clickToElement(driver, SM_LoginPageUI.SUBMIT_BUTTON_REGIST2);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject click_Todevice() {
		waitForElementClickAble(driver, SM_LoginPageUI.DEVICE);
		clickToElement(driver, SM_LoginPageUI.DEVICE);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject choose_Device(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.LIST_DEVICE, value);
		clickToElement(driver, SM_LoginPageUI.LIST_DEVICE, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject sendkeyToconfirm_date(String value) {
		waitForElementVisible(driver, SM_LoginPageUI.DATETIME_PICKER);
		sendkeyToElement(driver, SM_LoginPageUI.DATETIME_PICKER,value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject choose_Date(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYMANIC_PAGE_CHOOSE_DATE, value);
		clickToElement(driver, SM_LoginPageUI.DYMANIC_PAGE_CHOOSE_DATE, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}

	public UserRegisterPageObject clickTo_hourreview() {
		waitForElementClickAble(driver, SM_LoginPageUI.HOUR_REVIEW);
		clickToElement(driver, SM_LoginPageUI.HOUR_REVIEW);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject choose_hourreview(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_PAGE_CHOOSE_HOUR_REVIEW, value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_PAGE_CHOOSE_HOUR_REVIEW, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject clickTobutton_ok() {
		waitForElementClickAble(driver, SM_LoginPageUI.BUTTON_OK);
		clickToElement(driver, SM_LoginPageUI.BUTTON_OK);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject clickTosubmitbutton_regist3() {
		waitForElementClickAble(driver, SM_LoginPageUI.SUBMIT_BUTTON_REGIST3);
		clickToElement(driver, SM_LoginPageUI.SUBMIT_BUTTON_REGIST3);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
		

	}
	public UserRegisterPageObject sendToBirthday_textbox(String field, String value) {
		waitForElementVisible(driver, SM_LoginPageUI.DYNAMIC_FOR_BIRTHDAY, field);
		sendkeyToElement(driver, SM_LoginPageUI.DYNAMIC_FOR_BIRTHDAY,value, field);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
		

	}
	public UserRegisterPageObject sendkeyTopassword_textbox(String field, String value) {
		waitForElementVisible(driver, SM_LoginPageUI.DYNAMIC_PASSWORD, field);
		sendkeyToElement(driver, SM_LoginPageUI.DYNAMIC_PASSWORD,value, field);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}


	public UserRegisterPageObject sendkeyTo_Nationality(String value) {
			waitForElementVisible(driver, SM_LoginPageUI.NATIONALITY);
			sendkeyToElement(driver, SM_LoginPageUI.NATIONALITY, value);
			sendKeyEnter(driver,SM_LoginPageUI.NATIONALITY);
			return SumaPageGeneratorManager.getUserRegisterPage(driver);
		}
	public UserRegisterPageObject Select(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.HOUR_REVIEW);
		selectItemInCustomDropdown(driver, SM_LoginPageUI.HOUR_REVIEW,SM_LoginPageUI.LIST_HOUR_REVIEW, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}
	public UserRegisterPageObject acceptTopopup_confirm(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_BUTTON,value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_BUTTON, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

	}

	public UserRegisterPageObject clickTo_field(String field) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_FIELD,field);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_FIELD, field);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);

		
	}

	public UserRegisterPageObject acceptTopopup_confirmregister(String value) {
		waitForElementClickAble(driver, SM_LoginPageUI.DYNAMIC_BUTTON,value);
		clickToElement(driver, SM_LoginPageUI.DYNAMIC_BUTTON, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}
	public UserRegisterPageObject scroll_Tofield(String value) {
		waitForElementVisible(driver, SM_LoginPageUI.DYNAMIC_FIELD,value);
		scrollToElement(driver, SM_LoginPageUI.DYNAMIC_FIELD, value);
		return SumaPageGeneratorManager.getUserRegisterPage(driver);
	}
	 
}