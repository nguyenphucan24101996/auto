package pageUIs.Happys.Admin;

public class FirmBankingPageUI {

	public static final String DYMANIC_FIELD_SEARCH = "xpath=//label[contains(text(),'%s')]//following-sibling::div//input";
	public static final String SEARCH_BUTTON = "xpath=//button[@type='submit' and @class='btn btn-primary']";
	public static final String CHECKBOX = "xpath=//td[text()='%s']//preceding-sibling::td";
	public static final String CREATE_FB_BUTTON = "xpath=//button[contains(text(),'FB作成')]";
	public static final String TRANSFER_DATE = "xpath=//input[@id='transfer-date']";
	public static final String LIST_TYPE_TRANSFER = "xpath=//select[@id='transfer-type']";
//	public static final String BUTTON_OK = "xpath=//button[@class='btn btn-primary' and contains(text(),'OK')]";
	public static final String BUTTON_OK = "xpath=//button[text()='キャンセル']//preceding::div//button[contains(text(),'OK')]";
	public static final String FIELD_TRANSFER = "xpath=//label[@for='transfer-type']//span";
	

}
