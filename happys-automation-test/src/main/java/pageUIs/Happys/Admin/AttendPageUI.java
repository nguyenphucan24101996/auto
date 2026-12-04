package pageUIs.Happys.Admin;

public class AttendPageUI {
	
	public static final String DYMANIC_FIELD_SEARCH = "xpath=//label[contains(text(),'%s')]//following-sibling::div//input";
	public static final String BUTTON_SEARCH = "xpath=//button[@type='submit' and @class='btn btn-primary']";
	public static final String CHECKBOX_ATTEND = "xpath=//div[@class='table-responsive table-height text-center']//input";
	public static final String CHECKBOX_WAVE = "xpath=(//input[@type='checkbox' and @class='category'])[1]";
	public static final String CHECKBOX_BILLING = "xpath=(//input[@type='checkbox' and @class='category'])[2]";
	public static final String SAVE_ATTEND = "xpath=//button[contains(text(),'勤怠保存')]";
	public static final String FOR_ALL = "xpath=//label[contains(text(),'全件対象')]";
	public static final String CONFIRM_FOR_ALL = "xpath=//button[contains(text(),'全件全体確認')]";
	

}
