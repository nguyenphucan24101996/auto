package pageUIs.Happys.Admin;

public class BillingCalcPageUI {

	public static final String CLIENT_TEXTBOX_SEARCH = "xpath=//label[text()='得意先No.(開始)']//following-sibling::div//input";
	public static final String DYNAMIC_DATE_TEXTBOX_SEARCH = "xpath=//label[contains(text(),'%s')]//following-sibling::div//input";
	public static final String BUTTON_SEARCH = "xpath=//button[contains(text(),'検索')]";
	public static final String CHECKBOX = "xpath=//table[@class='table table-bordered table-striped table-sm text-nowrap']//following-sibling::tbody//tr//td//input";
	public static final String ROVISIONAL_INVOICE_OUTPUT = "xpath=//button[contains(text(),'請求計算')]";
	public static final String BUTON_OK = "xpath=//button[text()='OK']";
	public static final String DETAILS_LINK = "xpath=//span[contains(text(),'詳細')]";
	public static final String NUMBER_OF_ATTEND = "xpath=//th[text()='勤怠件数']//following-sibling::td//a";
	public static final String CLOSE_POPUP_ICON = "xpath=//span[text()='×']";
	public static final String EXPAND_SEARCH_CRITERIA = "xpath=//a[text()='検索条件を拡大']";
}
