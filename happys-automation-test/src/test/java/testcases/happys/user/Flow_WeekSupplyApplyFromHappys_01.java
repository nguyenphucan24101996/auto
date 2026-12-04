package testcases.happys.user;

import com.aventstack.extentreports.Status;
import commons.BasePage;
import commons.BaseTest;
import commons.GlobalConstants;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import reportConfig.ExtentTestManager;

import java.lang.reflect.Method;
import java.util.Random;

public class Flow_WeekSupplyApplyFromHappys_01 extends BaseTest {
	String emailAddress, password, happys_id, happys_password;
	public String note = "";
	private BasePage basePage;
	String projectPath = System.getProperty("user.dir");
	String phonenumber0, phonenumber1, phonenumber2, lastname, toDay, emergency_tel, phonenumber, birthday, year, month, date;

	@Parameters({"browser", "url"})
	@BeforeClass
	public void beforeClass(String browserName, String appUrl) {
		System.out.println("Run on " + browserName);
		init(browserName, appUrl);
		basePage = new BasePage();
		emailAddress = "antest" + generateFakeNumber() + generateFakeNumber_2() +  GlobalConstants.tail_email;
		phonenumber0 = GlobalConstants.phonenum;
		phonenumber1 = String.valueOf(generateFakeNumber_1());
		phonenumber2 = String.valueOf(generateFakeNumber_2());
		phonenumber = phonenumber0 + "-" + phonenumber1 + "-" + phonenumber2;
		lastname = "Create" + " " + generateFakeNumber();
		note = "ABC" + generateFakeNumber_2();
	}

	@Test

	public void TC01_Register_Information_At_Sumajob(Method method) {
		ExtentTestManager.startTest(method.getName(), "Register Staff");
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 01 - Register Staff");
		registerPage.clickToSubmitbutton_2();
		// registerPage.clickToSubmitbutton_3();.
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 02 - Input Information");
		registerPage.sendkeyToDynamicElement("姓", "Auto");
		registerPage.sendkeyToDynamicElement("名", lastname);
		registerPage.sendkeyToDynamicElement("姓(カナ)", GlobalConstants.surname);
		registerPage.sendkeyToDynamicElement("名(カナ)", GlobalConstants.firstname);
		registerPage.ClickToGender();
		registerPage.sleepInSecond(1);
		registerPage.ChooseGender("男性");
		registerPage.sendToBirthday_textbox("年", GlobalConstants.year);
		registerPage.sendToBirthday_textbox("月", GlobalConstants.month);
		registerPage.sendToBirthday_textbox("日", GlobalConstants.date);
		registerPage.sendkeyToDynamicElement("090", GlobalConstants.phonenum);
		registerPage.sendkeyToDynamicElement("1234", phonenumber1);
		registerPage.sendkeyToDynamicElement("5678", phonenumber2);
		registerPage.sendkeyToDynamicElement("example@test.com", emailAddress);
		System.out.println("Phone number is " + phonenumber);
		registerPage.sendkeyTopassword_textbox("password", GlobalConstants.password);
		registerPage.sendkeyTopassword_textbox("password_confirmation", GlobalConstants.password);
		registerPage.sendkeyTo_Nationality("日本");
		registerPage.clickTobutton("次へ");
		registerPage.sleepInSecond(1);
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 03 - Staff Register Date Time Interview");
		registerPage.sleepInSecond(5);
		registerPage.click_Todevice();
		registerPage.choose_Device("iPhone");
		registerPage.sendkeyToconfirm_date(GlobalConstants.toDay);
		registerPage.Select("23-24");
		registerPage.clickTobutton("予約する");
		registerPage.acceptTopopup_confirm("次へ");
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 04 - Staff UpdateProfile");
		basePage.sleepInSecond(2);
		registerPage.clickTo_field("住所");
		registerPage.inputInforToRegistPage("zip", GlobalConstants.zipcode);
		registerPage.inputInforToRegistPage("address1", GlobalConstants.address1);
		registerPage.inputInforToRegistPage("address2", GlobalConstants.address2);
		registerPage.clickTo_field("住所");
		basePage.sleepInSecond(2);
		registerPage.clickTo_field("最寄り駅");
		registerPage.inputInforToRegistPage("line", GlobalConstants.line);
		registerPage.inputInforToRegistPage("station", GlobalConstants.station);
		registerPage.clickTo_field("最寄り駅");
		basePage.sleepInSecond(2);
		registerPage.clickTo_field("身分");
		registerPage.clickToDropDownCareer();
		registerPage.Choosecareer("専門学校生");
		registerPage.inputInforToRegistPage("school_name", GlobalConstants.schoolname);
		registerPage.clickTo_field("身分");
		basePage.sleepInSecond(2);
		registerPage.clickTo_field("緊急連絡先");
		basePage.sleepInSecond(2);
		registerPage.inputInForToRegistPage2("emergency_name", GlobalConstants.emergencyname);
		registerPage.clickToRelation();
		registerPage.chooseRelation("兄弟姉妹");
		registerPage.inputInForToRegistPage2("emergency_zip", GlobalConstants.zipcode);
		registerPage.inputInForToRegistPage2("emergency_address1", GlobalConstants.address1);
		registerPage.inputInForToRegistPage2("emergency_address2", GlobalConstants.address2);
		registerPage.inputInForToRegistPage2("emergency_tel", GlobalConstants.emergencytel);
		basePage.sleepInSecond(2);
		registerPage.clickTo_field("緊急連絡先");
		basePage.sleepInSecond(2);
		registerPage.clickTo_field("給与受取方法");
		registerPage.clickTopaymentmethod();
		registerPage.choosePaymenttype("即払いまたは週払い(手渡し併用可能)");
		registerPage.inputInForBank("bank_code", GlobalConstants.bankcodeimme);
		registerPage.inputInForBank("bank_branch_code", GlobalConstants.bankbranchcodeimme);
		registerPage.inputInForBank("account_code", GlobalConstants.accountcodeime);
		registerPage.clickTo_field("給与受取方法");
		basePage.sleepInSecond(2);
		registerPage.clickTo_field("登録経緯");
		basePage.sleepInSecond(1);
		registerPage.ClickToWhere();
		basePage.sleepInSecond(1);
		registerPage.chooseWhere("SNS(Instagram/TikTok/Twitter)");
		registerPage.clickTo_field("例外規定項目選択");
		registerPage.clickTobutton("次へ");
		registerPage.clickTobutton("次へ");
//		registerPage.clickTobutton("動画を確認しました");
		registerPage.acceptTopopup_confirmregister("お仕事を探す");
		basePage.sleepInSecond(3);
		//registerPage.acceptTopopup_confirmregister("設定する");
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 05 - Register Staff Is Successful");
		// judgePage = interviewPage.openJudgePage(driver);

	}

	@Test
	public void TC02_Update_Information_And_Accept_Worker(Method method) {
		ExtentTestManager.startTest(method.getName(), "Accept Staff");
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 06 - Process Approve Staff");
		loginPage.loginAsuser(GlobalConstants.happysid, GlobalConstants.happyspassword);
		judgePage = loginPage.openJudgePage(driver);
		judgePage.clickTodetails(phonenumber);
		judgePage.sendkeyTo_field("郵便番号", "1", GlobalConstants.zipcode);
		judgePage.sendkeyTo_field("郵便番号", "2", GlobalConstants.zipcode);
		judgePage.sendkeyTo_field("住所（番地まで）", "1", GlobalConstants.addressupdate);
		judgePage.sendkeyTo_field("住所（番地まで）", "2", GlobalConstants.addressupdate);
		judgePage.sendkeyTo_field("路線", GlobalConstants.street);
		judgePage.sendkeyTo_field("最寄駅", GlobalConstants.station);
		judgePage.sendkeyTo_field("お名前", GlobalConstants.name);
		judgePage.inputToemergency_tel("emergency_tel1", phonenumber0);
		judgePage.inputToemergency_tel("emergency_tel2", phonenumber1);
		judgePage.inputToemergency_tel("emergency_tel3", phonenumber2);
		judgePage.selectTo_Situation("該当項目なし");
		judgePage.selectTo_Checkidcard("確認中");
		basePage.sleepInSecond(1);
		judgePage.scrollTo_Moviecheckdate();
		judgePage.checkTo_checkbox("動画閲覧状況");
		judgePage.checkTo_checkbox("写真アップロード済み");
		judgePage.checkTo_checkbox("面接済み");
		judgePage.clickTo_submit();
		judgePage.sleepInSecond(2);
		judgePage.clickTo_approve();
		judgePage.sleepInSecond(2);
		basePage.acceptAlert(driver);
		judgePage.sleepInSecond(2);
		judgePage.verifyToAlter_success("登録が完了しました");
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 07 - Register Successful");
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 07 - Register Successful");
		judgePage.sleepInSecond(1);
		basePage.waitForPageLoaded();
		judgePage.openStaffPage();
	}

	@Test
	public void TC03_Create_Order_With_WeekSupply(Method method) {
		ExtentTestManager.startTest(method.getName(), "Create new order");
		ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 08 - Create Order");
		basePage.sleepInSecond(1);
		staffPage.sendkeyTo_field("番号", phonenumber);
		staffPage.clickTo_buttonsearch();
		basePage.sleepInSecond(1);
		staffPage.clickTo_detailstaff();
		staffPage.getTo_staffid();
		staffPage.clickTo_tab("詳細");
		basePage.sleepInSecond(1);
		staffPage.changeStatus_dispatch();
		staffPage.clickTo_buttonSave();
//		orderPage.createOrder1(GlobalConstants.toDay, GlobalConstants.toDay, note,"","","非公開（スポット）");
		orderPage.createOrder(GlobalConstants.toDay, GlobalConstants.toDay, note);
		orderPage.openTo_sumajob();
	}

	@Test
	public void TC04_Arrange_Job() {
		System.out.println("Step 9 - Arrange Job For Staff ");
		basePage.openPageUrl(driver, GlobalConstants.arrangelink);
		basePage.sleepInSecond(4);
		arrangePage.sendkeyTo_field("就業日(開始)", GlobalConstants.toDay);
		arrangePage.sendkeyTo_field("就業日(終了)", GlobalConstants.toDay);
		orderPage.clickTo_staffField();
		arrangePage.sendkeyTo_field("受注No.", orderPage.ordercreateNo);
		arrangePage.clickTo_buttonSearch();
		basePage.sleepInSecond(4);
		arrangePage.clickTo_buttonArrange();
		basePage.sleepInSecond(2);
		arrangePage.sendkeyTo_textboxStaffid(staffPage.StaffID_Value);
		basePage.sleepInSecond(2);
		arrangePage.arrangeRandomStatusOrder();
		arrangePage.clickTo_buttonVerifystaff();
		arrangePage.clickTo_buttonArrange_ofpopup();
		arrangePage.acceptTo_alter();
		System.out.println("Arrange Successful");
	}

	@Test
	public void TC05_Attend_Input() {
		arrangePage.openPageUrl(driver, GlobalConstants.attendinputlink);
		attendPage.sendkeyTo_field("就業日(開始)", GlobalConstants.toDay);
		attendPage.sendkeyTo_field("就業日(終了)", GlobalConstants.toDay);
		attendPage.sendkeyTo_field("受注No.", orderPage.ordercreateNo);
		attendPage.sendkeyTo_field("スタッフNo.", staffPage.StaffID_Value);
		attendPage.clickTo_buttonsearch();
		basePage.sleepInSecond(2);
		attendPage.checkTo_attend();
		basePage.sleepInSecond(2);
		attendPage.checkTo_wave();
		basePage.sleepInSecond(2);
		attendPage.checkTo_billing();
		basePage.sleepInSecond(2);
		attendPage.scrollTo_button();
		attendPage.clickTo_saveAttend();
		basePage.acceptAlert(driver);

	}

	@Test
	public void TC06_Wage_Week_Supply() {
		basePage.openPageUrl(driver, GlobalConstants.waveweeksupplylink);
		wwsPage.sendkeyTo_field("就業日(開始)", GlobalConstants.toDay);
		wwsPage.sendkeyTo_field("スタッフNo.", staffPage.StaffID_Value);
		wwsPage.sendkeyTo_field("就業日(終了)", GlobalConstants.toDay);
		wwsPage.clickTo_buttonSearch();
		basePage.sleepInSecond(2);
		wwsPage.clickTo_checkBox();
		wwsPage.clickTo_buttonCalculation();
		wwsPage.verifyTo_popupConfirm();
		wwsPage.clickTo_buttonOk();
		// wwsPage.verifyTo_alertSuccess();
	}

	@Test
	public void TC07_Firm_Banking_Export() {
		basePage.openPageUrl(driver, GlobalConstants.FIRMBANKING_LINK);
		fbPage.sendkeyTo_staffField("スタッフNo.", staffPage.StaffID_Value);
		fbPage.sendkeyTo_staffField("～", staffPage.StaffID_Value);
		fbPage.clickTo_buttonSearch();
		basePage.sleepInSecond(5);
		fbPage.checkTo_checkBox(fbPage.parseStaff(staffPage.StaffID_Value));
		fbPage.clickTo_fbButton();
		basePage.sleepInSecond(4);
		fbPage.sendkeyTo_transferDate();
		fbPage.selectTo_transferType();
		fbPage.clickTo_transfer();
		basePage.sleepInSecond(3);
		fbPage.clickTo_buttonOk();
	}

	@Test
	public void TC08_Billing_Calc() {
		basePage.openPageUrl(driver, GlobalConstants.BILLINGCALC_LINK);
		billingcalcPage.sendkeyTo_clientNo(GlobalConstants.clientNo);
		billingcalcPage.sendkeyTo_field("就業日(開始)", GlobalConstants.toDay);
		billingcalcPage.sendkeyTo_field("就業日(終了)", GlobalConstants.toDay);
		billingcalcPage.clickTo_buttonSearch();
		basePage.sleepInSecond(2);
		billingcalcPage.clickTo_checkBox();
		billingcalcPage.clickTo_exportFile();
		billingcalcPage.clickTo_Ok();
		basePage.acceptAlert(driver);
		billingcalcPage.openTo_url(GlobalConstants.BILLING_EXPORT_LINK);

	}

	@Test
	public void TC09_Billing_Export() {
		basePage.sleepInSecond(2);
		billingexportPage.sendkeyTo_clientNo(GlobalConstants.clientNo);
		billingexportPage.sendkeyTo_startDate(GlobalConstants.toDay);
		basePage.sleepInSecond(1);
		billingexportPage.sendkeyTo_endDate(GlobalConstants.toDay);
		billingexportPage.clickTo_buttonSearch();
		basePage.sleepInSecond(2);
		billingexportPage.clickTo_selectAll();
		// billingexportPage.clickTo_checkBox();
		billingexportPage.clickTo_exportFile();
		billingexportPage.clickTo_Ok();
	}
	@AfterClass
	public void afterClass() {
		driver.quit();
	}

	public int generateFakeNumber_1() {
		Random rand = new Random();
		return rand.nextInt(8999) + 1000;
	}

	public int generateFakeNumber_2() {

		Random rand = new Random();
		return rand.nextInt(8999) + 1000;
	}


}
