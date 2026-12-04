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

public class Flow_ImmediatelySupplyFromSumajob extends BaseTest {
    String id, password, birthday, year, month, date, happys_id, happys_password;
    public String note = "";
    private BasePage basePage;
    //	private WebDriver driver;
    String projectPath = System.getProperty("user.dir");
    String phonenumber, phonenumber0, phonenumber1, phonenumber2, emergency_tel, toDay, lastname, emailAddress;


    @Parameters({"browser", "url"})
    @BeforeClass
    public void beforeClass(String browserName, String appUrl) {
        System.out.println("Run on " + browserName);
        init(browserName, appUrl);
        basePage = new BasePage();
        phonenumber0 = GlobalConstants.phonenum;
        phonenumber1 = String.valueOf(generateFakeNumber_1());
        phonenumber2 = String.valueOf(generateFakeNumber_2());
        phonenumber = phonenumber0 + "-" + phonenumber1 + "-" + phonenumber2;
        emailAddress = "antest" + generateFakeNumber() + generateFakeNumber_2() +  GlobalConstants.tail_email;
        lastname = "Create" + " " + generateFakeNumber();
        note = "ABC" + generateFakeNumber_2();
    }

    @Test
    public void TC01_Register_Information_At_Sumajob_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Register Staff");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 01 - Register Staff");
        registerPage.clickToSubmitbutton_2();
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 02 - Input Information");
        registerPage.sendkeyToDynamicElement("姓", "Auto");
        registerPage.sendkeyToDynamicElement("名", lastname);
        registerPage.sendkeyToDynamicElement("姓(カナ)", GlobalConstants.surname);
        registerPage.sendkeyToDynamicElement("名(カナ)", GlobalConstants.firstname);
        registerPage.ClickToGender();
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
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 03 - Staff Register Date Time Interview");
        registerPage.sleepInSecond(5);
        registerPage.click_Todevice();
        registerPage.choose_Device("iPhone");
        basePage.sleepInSecond(3);
        registerPage.sendkeyToconfirm_date(GlobalConstants.toDay);
        basePage.sleepInSecond(2);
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
//        registerPage.clickTobutton("動画を確認しました");
        registerPage.acceptTopopup_confirmregister("お仕事を探す");
        basePage.sleepInSecond(3);
        //registerPage.acceptTopopup_confirmregister("設定する");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 05 - Register Staff Is Successful");
        // judgePage = interviewPage.openJudgePage(driver);
    }

    @Test
    public void TC02_Update_Information_And_Accept_Worker_With_ImmediatelySupply(Method method) {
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
        judgePage.sleepInSecond(1);
        basePage.waitForPageLoaded();
        judgePage.openStaffPage();

    }

    @Test
    public void TC03_Create_Order_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Create new order");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 08 - Create Order");
        basePage.sleepInSecond(3);
        staffPage.sendkeyTo_field("番号", phonenumber);
        staffPage.clickTo_buttonsearch();
        basePage.sleepInSecond(5);
        staffPage.clickTo_detailstaff();
        staffPage.getTo_staffid();
        staffPage.clickTo_tab("詳細");
        basePage.sleepInSecond(1);
        staffPage.changeStatus_dispatch();
        staffPage.clickTo_buttonSave();
        orderPage.createOrder1(GlobalConstants.toDay, GlobalConstants.toDay, note,"","","非公開（スポット）","受注確定済");
//        orderPage.createOrder(GlobalConstants.toDay, GlobalConstants.toDay, note);
        orderPage.openTo_sumajob();

    }

    @Test
    public void TC04_Apply_Order_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Apply order");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 09 - Apply Job At Sumajob");
        basePage.sleepInSecond(6);
        sumahomePage.acceptTo_popupConfirm();
        basePage.sleepInSecond(3);
        sumahomePage.select_City("北海道");
        sumahomePage.sendkeyTo_startDate(GlobalConstants.toDay);
        sumahomePage.sendkeyTo_endDate(GlobalConstants.toDay);
        sumahomePage.sendkeyTo_searchTextbox(orderPage.orderNote);
        sumahomePage.clickTo_searchButton();
        basePage.sleepInSecond(2);
        System.out.println("Order Note " + orderPage.orderNote);
        sumahomePage.clickTo_applyJob(orderPage.orderNote);
        basePage.sleepInSecond(2);
        sumahomePage.clickTo_apply();
        basePage.sleepInSecond(2);
        sumahomePage.clickTo_confirmButton();
        sumahomePage.clickTo_submitButton();
        sumahomePage.openTo_judgePage();

    }

    @Test
    public void TC05_Approve_Order_At_Screen_ArrangeJudge_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Approve Order For Staff");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 10 - Apply Job At Sumajob");
        arrangejudgePage.sendkeyTo_startDate(GlobalConstants.toDay);
        arrangejudgePage.sendkeyTo_endDate(GlobalConstants.toDay);
        arrangejudgePage.sendkeyTo_field("スタッフNo.", staffPage.StaffID_Value);
        arrangejudgePage.clickTo_searchButton();
        basePage.sleepInSecond(2);
        arrangejudgePage.clickTo_checkbox();
        arrangejudgePage.clickTo_save();

    }

    @Test
    public void TC06_ArrangeMorningDuty_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Arrange Morning Duty");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 11 - Arrange Morning Duty");
        basePage.sleepInSecond(2);
        basePage.openPageUrl(driver, GlobalConstants.ARRANGE_MORNINGDUTY_LINK);
        basePage.sleepInSecond(4);
        arrangemorningdutyPage.sendkeyTo_field("就業日(開始)", GlobalConstants.toDay);
        arrangemorningdutyPage.sendkeyTo_field("就業日(終了)", GlobalConstants.toDay);
        arrangemorningdutyPage.sendkeyTo_field("得意先No.(開始)", GlobalConstants.clientNo);
        arrangemorningdutyPage.sendkeyTo_field("スタッフNo.", staffPage.StaffID_Value);
        arrangemorningdutyPage.sendkeyTo_field("受注No.", orderPage.ordercreateNo);
        arrangemorningdutyPage.clickTo_searchButton();
        arrangemorningdutyPage.sleepInSecond(4);
        arrangemorningdutyPage.clickTo_checkBox();
        arrangemorningdutyPage.sleepInSecond(4);
        arrangemorningdutyPage.clickTo_saveButton();
        arrangemorningdutyPage.sleepInSecond(2);
        arrangemorningdutyPage.clickTo_okButton();
    }

    @Test
    public void TC07_Attend_Input_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Attendance");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 12 - Attend And Create Billing");
        basePage.sleepInSecond(5);
        basePage.openPageUrl(driver, GlobalConstants.attendinputlink);
        basePage.sleepInSecond(5);
        attendPage.sendkeyTo_field("就業日(開始)", GlobalConstants.toDay);
        attendPage.sendkeyTo_field("就業日(終了)", GlobalConstants.toDay);
        attendPage.sendkeyTo_field("受注No.", orderPage.ordercreateNo);
        attendPage.sendkeyTo_field("スタッフNo.", staffPage.StaffID_Value);
        attendPage.clickTo_buttonsearch();
        attendPage.sleepInSecond(4);
        attendPage.checkTo_attend();
        attendPage.checkTo_wave();
        attendPage.checkTo_billing();
        attendPage.scrollTo_button();
        attendPage.clickTo_saveAttend();
        attendPage.acceptAlert(driver);

    }

    @Test
    public void TC08_Sumajob_RequestPayment_Immediatelysupply_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Request Payment Method");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 13 - At Sumajob Request Payment Method");
        attendPage.openPageUrl(driver, GlobalConstants.JOBRESULT_LINK);
        jobresultPage.sleepInSecond(5);
        jobresultPage.scrollToCheckBox();
        jobresultPage.clickToCheckBox();
        jobresultPage.clickToDynamicButton("即払い申請");
        jobresultPage.sleepInSecond(2);
        jobresultPage.clickToDynamicButton("申請する");
        jobresultPage.sleepInSecond(2);
        jobresultPage.clickToDynamicButton("OK");

    }

    @Test
    public void TC09_Wage_Immediately_Supply_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Calculator wage");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 14 - Calculator Wage");
        immediatePage.openPageUrl(driver, GlobalConstants.WAGE_IMMEDIATELY_LINK);
        immediatePage.sleepInSecond(2);
        immediatePage.sendkeyTo_field("就業日(開始)", GlobalConstants.toDay);
        immediatePage.sendkeyTo_field("就業日(終了)", GlobalConstants.toDay);
        immediatePage.sendkeyTo_field("スタッフNo.", staffPage.StaffID_Value);
        immediatePage.clickTo_buttonSearch();
        immediatePage.sleepInSecond(2);
        immediatePage.clickTo_checkBox();
        immediatePage.clickTo_buttonCalculation();
        immediatePage.verifyTo_popupConfirm();
        immediatePage.clickTo_buttonOk();
        immediatePage.verifyTo_alertSuccess();
    }


    public void TC10_Transfer_Request_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Transfer Request");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 15 - Transfer Request");
        immediatePage.openPageUrl(driver, GlobalConstants.TRANSFER_REQUEST_LINK);
        transferPage.sleepInSecond(3);
        transferPage.sendkeyTo_field("スタッフNo.(開始)", staffPage.StaffID_Value);
        transferPage.sendkeyTo_field("スタッフNo.(終了)", staffPage.StaffID_Value);
        transferPage.clickTo_buttonSearch();
        transferPage.sleepInSecond(3);
        transferPage.clickTo_buttonCheckall();
        transferPage.clickTo_buttonTransfer();
        transferPage.sleepInSecond(2);
        transferPage.verifyTo_popupConfirm();
        transferPage.clickTo_buttonOk();
        transferPage.sleepInSecond(3);
        transferPage.acceptAlert(driver);
    }

    public void TC11_Billing_Calc_With_ImmediatelySupply(Method method) {
        ExtentTestManager.startTest(method.getName(), "Calculator Bill");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 16 - Calculator Billing");
        basePage.openPageUrl(driver, GlobalConstants.BILLINGCALC_LINK);
        billingcalcPage.sendkeyTo_clientNo(GlobalConstants.clientNo);
        billingcalcPage.sendkeyTo_field("就業日(開始)", GlobalConstants.toDay);
        billingcalcPage.sendkeyTo_field("就業日(終了)", GlobalConstants.toDay);
        billingcalcPage.clickTo_buttonSearch();
        billingcalcPage.sleepInSecond(5);
        billingcalcPage.clickTo_checkBox();
        billingcalcPage.clickTo_exportFile();
        billingcalcPage.clickTo_Ok();
        billingcalcPage.acceptAlert(driver);
        billingcalcPage.openTo_url(GlobalConstants.BILLING_EXPORT_LINK);

    }

    public void TC12_Billing_Export_With_ImmediatelySupply(Method method) throws Exception {
        ExtentTestManager.startTest(method.getName(), "Calculator Bill");
        ExtentTestManager.getTest().log(Status.INFO, "Mainflow - HAPPYS - Step 17 - Export Billing");
        basePage.sleepInSecond(4);
        billingexportPage.sendkeyTo_clientNo(GlobalConstants.clientNo);
        billingexportPage.sendkeyTo_startDate(GlobalConstants.toDay);
        billingexportPage.sleepInSecond(1);
        billingexportPage.sendkeyTo_endDate(GlobalConstants.toDay);
        billingexportPage.clickTo_buttonSearch();
        billingexportPage.sleepInSecond(2);
        billingexportPage.clickTo_selectAll();
        billingexportPage.clickTo_exportFile();
        billingexportPage.clickTo_Ok();
        billingexportPage.sleepInSecond(8);
        billingexportPage.checkTo_downloadFileXlxs();
    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}
