package pageObjects.Happys.Admin;

import commons.BasePage;
import commons.GlobalConstants;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageUIs.Happys.Admin.OrderPageUI;

import java.util.Random;

public class UserOrderPageObject extends BasePage {
	private WebDriver driver;
	private WebDriverWait explicitWait;
	public static String ordercopyNo = "";
	public static String ordercreateNo = "";
	public static String orderNote = "";

	public static String parrentID = "";

	public UserOrderPageObject(WebDriver driver) {
		this.driver = driver;

	}

	public UserOrderPageObject copyOrder(String startDate, String endDate) {
		openPageUrl(driver, GlobalConstants.DEFAULT_ORDER_COPY);
		sleepInSecond(2);
		waitForElementClickAble(driver, OrderPageUI.BUTTON_COPY);
		clickToElement(driver, OrderPageUI.BUTTON_COPY);
		sleepInSecond(2);
		swtichPageMulti(driver);
		sendkeyToElement(driver, OrderPageUI.RECEIVED_ORDER_DATE, startDate);
		sendkeyToElement(driver, OrderPageUI.WORKING_DAY1, endDate);
		//clickToElement(driver, OrderPageUI.ORDER_MANAGEMENT_SYSTEM);
		selectRandomStatusOrder2(driver, OrderPageUI.RECEIVED_ORDER_CLASS);
		//selectItemInDefaultDropdown(driver,OrderPageUI.RECRUITMENT_TYPE,"受注確定済");
		sleepInSecond(2);
		clickToElement(driver, OrderPageUI.BUTTON_CREATE_ORDER);
		Assert.assertEquals(getElementText(driver,OrderPageUI.MESSAGE_CREATE_ORDER_SUCCESSFUL),"受注（固定項目）の登録が完了しました。");
		waitForElementVisible(driver, OrderPageUI.MAIN_ID);
		ordercopyNo = getAttreibuteValue(driver, OrderPageUI.MAIN_ID, "value") + "-"
				+ getAttreibuteValue(driver, OrderPageUI.SUB_ID, "value");
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject clickTo_staffField() {
		waitForElementClickAble(driver, OrderPageUI.STAFF_NO_FIELD);
		clickToElement(driver, OrderPageUI.STAFF_NO_FIELD);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject openTo_orderCreate() {
		openPageUrl(driver, GlobalConstants.ORDER_CREATE_LINK);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject clickTo_client() {
		waitForElementClickAble(driver, OrderPageUI.FIELD_CLIENT);
		clickToElement(driver, OrderPageUI.FIELD_CLIENT);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject sendTo_fieldsearchClient() {
		waitForElementVisible(driver, OrderPageUI.POP_UP_CLIENT);
		sendkeyToElement(driver, OrderPageUI.SEARCH_CLIENT, GlobalConstants.clientNo);
		clickToElement(driver, OrderPageUI.BUTTON_SEARCH_CLIENT);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject chooseTo_clientNo() {
		waitForElementClickAble(driver, OrderPageUI.BUTTON_CHOOSE_CLIENT);
		clickToElement(driver, OrderPageUI.BUTTON_CHOOSE_CLIENT);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject chooseTo_organization() {
		waitForElementClickAble(driver, OrderPageUI.ORGANIZATION);
		clickToElement(driver, OrderPageUI.ORGANIZATION);
		waitForElementClickAble(driver, OrderPageUI.VALUE_ORGANIZATION);
		clickToElement(driver, OrderPageUI.VALUE_ORGANIZATION);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject chooseTo_spot() {
		waitForElementClickAble(driver, OrderPageUI.SPOT);
		clickToElement(driver, OrderPageUI.SPOT);
		waitForElementClickAble(driver, OrderPageUI.VALUE_SPOT);
		clickToElement(driver, OrderPageUI.VALUE_SPOT);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject chooseTo_business() {
		waitForElementClickAble(driver, OrderPageUI.BUSINESS);
		clickToElement(driver, OrderPageUI.BUSINESS);
		waitForElementClickAble(driver, OrderPageUI.VALUE_BUSINESS);
		clickToElement(driver, OrderPageUI.VALUE_BUSINESS);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject sendkeyTo_note(String value) {
		waitForElementVisible(driver, OrderPageUI.NOTE);
		sendkeyToElement(driver, OrderPageUI.NOTE, value);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject clickTo_save() {
		waitForElementClickAble(driver, OrderPageUI.SAVE_WHEN_CREATE);
		clickToElement(driver, OrderPageUI.SAVE_WHEN_CREATE);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject clickTo_shiftPattern() {
		waitForElementClickAble(driver, OrderPageUI.SHIFT_PATTERN_LINK);
		clickToElementByJS(driver, OrderPageUI.SHIFT_PATTERN_LINK);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject selectTo_shift(String value) {
		waitForElementClickAble(driver, OrderPageUI.SHIFT);
		selectItemInDefaultDropdown(driver, OrderPageUI.SHIFT, value);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject inputTo_breakTimestart(String time) {
		waitForElementVisible(driver, OrderPageUI.START_TIME1);
		sendkeyToElement(driver, OrderPageUI.START_TIME1, time);
		sendkeyToElement(driver, OrderPageUI.START_TIME1, Keys.chord(Keys.SHIFT, Keys.ARROW_UP));
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject inputTo_breakTimeend(String time) {
		waitForElementVisible(driver, OrderPageUI.END_TIME1);
		sendkeyToElement(driver, OrderPageUI.END_TIME1, time);
		sendkeyToElement(driver, OrderPageUI.END_TIME1, Keys.chord(Keys.SHIFT, Keys.ARROW_UP));
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject choose_managament() {
		waitForElementClickAble(driver, OrderPageUI.ORDER_MANAGEMENT_SYSTEM);
		clickToElement(driver, OrderPageUI.ORDER_MANAGEMENT_SYSTEM);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	public UserOrderPageObject sendkeyTo_placedPersons(String value) {
		waitForElementVisible(driver, OrderPageUI.PLACED_PERSONS);
		sendkeyToElement(driver, OrderPageUI.PLACED_PERSONS,value);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	public UserOrderPageObject clickTo_saveShift() {
		waitForElementClickAble(driver, OrderPageUI.SAVE_SHIFT);
		clickToElement(driver, OrderPageUI.SAVE_SHIFT);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	public UserOrderPageObject switch_tab_3_sub1() {
		waitForElementClickAble(driver, OrderPageUI.TAB_PRICE);
		clickToElement(driver, OrderPageUI.TAB_PRICE);	
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	
	public UserOrderPageObject sendkeysTo_supplybasicUnitprice(String value) {
		waitForElementVisible(driver, OrderPageUI.SUPPLY_BASICS_UNIT_PRICE);
		sendkeyToElement(driver, OrderPageUI.SUPPLY_BASICS_UNIT_PRICE,value);	
		return HappysPageGeneratorManager.getOrderPage(driver);
		}
	public UserOrderPageObject sendkeysTo_claimbasicUnitprice(String value) {
		waitForElementVisible(driver, OrderPageUI.CLAIM_BASICS_UNIT_PRICE);
		sendkeyToElement(driver, OrderPageUI.CLAIM_BASICS_UNIT_PRICE,value);	
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	public UserOrderPageObject clickTo_detailsPrice() {
		waitForElementClickAble(driver, OrderPageUI.DETAILS_PRICE);
		clickToElement(driver, OrderPageUI.DETAILS_PRICE);	
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	public UserOrderPageObject clickTo_savePrice() {
		waitForElementClickAble(driver, OrderPageUI.SAVE_PRICE);
		clickToElement(driver, OrderPageUI.SAVE_PRICE);	
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	
	public UserOrderPageObject swtichTo_noteTab() {
		waitForElementClickAble(driver, OrderPageUI.NOTE_TAB);
		clickToElement(driver, OrderPageUI.NOTE_TAB);	
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	public UserOrderPageObject inputTo_fieldNote(String field, String value) {
		waitForElementVisible(driver, OrderPageUI.DYNAMIC_NOTE,field);
		sendkeyToElement(driver, OrderPageUI.DYNAMIC_NOTE,value,field);	
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	public UserOrderPageObject clickTo_saveNote() {
		waitForElementClickAble(driver, OrderPageUI.SAVE_NOTE_BUTTON);
		clickToElement(driver, OrderPageUI.SAVE_NOTE_BUTTON);	
		return HappysPageGeneratorManager.getOrderPage(driver);
	}
	public UserOrderPageObject openTo_sumajob() {
		openPageUrl(driver,GlobalConstants.SUMAJOB_LINK);
		return HappysPageGeneratorManager.getOrderPage(driver);
	}

	public UserOrderPageObject createOrder(String startDate, String endDate, String note) {
		openTo_orderCreate();
		sleepInSecond(1);
		sendkeyToElement(driver, OrderPageUI.RECEIVED_ORDER_DATE, startDate);
		sendkeyToElement(driver, OrderPageUI.WORKING_DAY1, startDate);
		clickTo_client();
		sendTo_fieldsearchClient();
		chooseTo_clientNo();
		chooseTo_organization();
		chooseTo_spot();
		chooseTo_business();
		sendkeyTo_note(note);
		//choose_managament();
		selectRandomStatusOrder2(driver, OrderPageUI.RECEIVED_ORDER_CLASS);
		//selectItemInDefaultDropdown(driver,OrderPageUI.RECRUITMENT_TYPE,"受注確定済");
		sleepInSecond(1);
		clickTo_save();
		sleepInSecond(2);
		ordercreateNo = getAttreibuteValue(driver, OrderPageUI.MAIN_ID, "value") + "-"
				+ getAttreibuteValue(driver, OrderPageUI.SUB_ID, "value");
		System.out.println("Order No is : "+ ordercreateNo);
		clickTo_shiftPattern();
		selectTo_shift("日勤");
		inputTo_breakTimestart("10:00");
		inputTo_breakTimeend("11:00");
		inputTo_breakTimeend("11:00");
		sendkeyTo_placedPersons("10");
		sleepInSecond(2);
		clickTo_saveShift();
		switch_tab_3_sub1();
		clickTo_detailsPrice();
		sleepInSecond(2);
		sendkeysTo_supplybasicUnitprice("10000");
		sendkeysTo_claimbasicUnitprice("12500");
		clickTo_savePrice();
		swtichTo_noteTab();
		inputTo_fieldNote("スマジョブ求人タイトル","Note12" + generateFakeNumber_2());
		inputTo_fieldNote("スマジョブ求人内容","スマジョブ求人内容" + generateFakeNumber_2());
		inputTo_fieldNote("入職経路","入職経路" + generateFakeNumber_2());
		inputTo_fieldNote("注意事項","注意事項" + generateFakeNumber_2());
		inputTo_fieldNote("便宜供与","便宜供与" + generateFakeNumber_2());
		inputTo_fieldNote("特記事項（得意先）","特記事項（得意先）" + generateFakeNumber_2());
		inputTo_fieldNote("特記事項（スタッフ）","特記事項（スタッフ）" + generateFakeNumber_2());
		inputTo_fieldNote("配置備考","配置備考" + generateFakeNumber_2());
		inputTo_fieldNote("勤怠備考","勤怠備考" + generateFakeNumber_2());
		inputTo_fieldNote("請求備考","請求備考" + generateFakeNumber_2());
		clickTo_saveNote();
		sleepInSecond(2);
		orderNote = getElementText(driver, OrderPageUI.NOTE_12);
		System.out.println("Order Note is : " + orderNote);
		selectRandomStatusOrder(driver, OrderPageUI.RECEIVED_ORDER_CLASS);
		sleepInSecond(1);
		clickTo_save();
		return HappysPageGeneratorManager.getOrderPage(driver);

	}
	public UserOrderPageObject createOrder1(String startDate, String endDate, String note,String type,String day,String valueReceivedOrderClass, String typeWork) {
		openTo_orderCreate();
		sleepInSecond(2);
		sendkeyToElement(driver, OrderPageUI.RECEIVED_ORDER_DATE, startDate);
		sendkeyToElement(driver, OrderPageUI.WORKING_DAY1, startDate);
		clickTo_client();
		sendTo_fieldsearchClient();
		chooseTo_clientNo();
		chooseTo_organization();
		chooseTo_spot();
		chooseTo_business();
		sendkeyTo_note(note);
		//choose_managament();
		selectItemInDefaultDropdown(driver,OrderPageUI.RECEIVED_ORDER_CLASS,valueReceivedOrderClass);
	//	selectItemInDefaultDropdown(driver,OrderPageUI.RECRUITMENT_TYPE,typeWork);
		if(type.equals("long")) {
			clickToElement(driver,OrderPageUI.change_employment);
			sendkeyToElement(driver, OrderPageUI.working_date2, endDate);
		}
		if(day.equals("monday")){
			clickToElement(driver,OrderPageUI.mon_day);
		}
		//clickToElement(driver,OrderPageUI.shift_work_flag);
		sleepInSecond(1);
		clickTo_save();
		sleepInSecond(2);
		ordercreateNo = getAttreibuteValue(driver, OrderPageUI.MAIN_ID, "value") + "-"
				+ getAttreibuteValue(driver, OrderPageUI.SUB_ID, "value");
		System.out.println("Order No is : "+ ordercreateNo);
		clickTo_shiftPattern();
		selectTo_shift("日勤");
		inputTo_breakTimestart("10:00");
		inputTo_breakTimeend("11:00");
		inputTo_breakTimeend("11:00");
		sendkeyTo_placedPersons("10");
		sleepInSecond(2);
		clickTo_saveShift();
		switch_tab_3_sub1();
		clickTo_detailsPrice();
		sleepInSecond(2);
		sendkeysTo_supplybasicUnitprice("10000");
		sendkeysTo_claimbasicUnitprice("12500");
		clickTo_savePrice();
		swtichTo_noteTab();
		inputTo_fieldNote("スマジョブ求人タイトル","Note12" + generateFakeNumber_2());
		inputTo_fieldNote("スマジョブ求人内容","スマジョブ求人内容" + generateFakeNumber_2());
		inputTo_fieldNote("入職経路","入職経路" + generateFakeNumber_2());
		inputTo_fieldNote("注意事項","注意事項" + generateFakeNumber_2());
		inputTo_fieldNote("便宜供与","便宜供与" + generateFakeNumber_2());
		inputTo_fieldNote("特記事項（得意先）","特記事項（得意先）" + generateFakeNumber_2());
		inputTo_fieldNote("特記事項（スタッフ）","特記事項（スタッフ）" + generateFakeNumber_2());
		inputTo_fieldNote("配置備考","配置備考" + generateFakeNumber_2());
		inputTo_fieldNote("勤怠備考","勤怠備考" + generateFakeNumber_2());
		inputTo_fieldNote("請求備考","請求備考" + generateFakeNumber_2());
		clickTo_saveNote();
		sleepInSecond(2);
		orderNote = getElementText(driver, OrderPageUI.NOTE_12);
		System.out.println("Order Note is : " + orderNote);
		selectRandomStatusOrder(driver, OrderPageUI.RECEIVED_ORDER_CLASS);
		sleepInSecond(1);
		clickTo_save();
		return HappysPageGeneratorManager.getOrderPage(driver);

	}

	public void getOrderId(WebDriver driver) {

		// String main = get
	}

	public void getWindow(WebDriver driver) {
		parrentID = driver.getWindowHandle();
	}
	public int generateFakeNumber_2() {

		Random rand = new Random();
		return rand.nextInt(8999) + 1000;
	}

}
