package pageUIs.Happys.Admin;

public class BillingExportPageUI {

	public static final String CLIENT_TEXTBOX_SEARCH = "xpath=//label[text()='得意先No.(開始)']//following-sibling::div//input";
	public static final String START_DATE = "xpath=//input[@id='start-date']";
	public static final String END_DATE = "xpath=//input[@id='end-date']";
	public static final String DYNAMIC_DATE_TEXTBOX_SEARCH = "xpath=//label[contains(text(),'%s')]//following-sibling::div//input";
	public static final String BUTTON_SEARCH = "xpath=//button[contains(text(),'検索')]";
	public static final String CHECKBOX = "xpath=//table[@class='table table-bordered table-striped table-sm text-nowrap']//following-sibling::tbody//tr//td//input";
	public static final String ROVISIONAL_INVOICE_OUTPUT = "xpath=//button[contains(text(),'請求書出力')]";
	public static final String BUTON_OK = "xpath=//button[text()='OK']";
	public static final String SELECT_ALL = "xpath=//label[@id='btn-selected-all']";
	public static final String CHECKBOX_BILL = "xpath=//input[@id='bill-format']";
}
