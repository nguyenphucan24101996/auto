package pageUIs.Happys.Admin;

public class ArrangeJudgePageUI {

	public static final String START_DATE = "xpath=//input[@id='start-date']";
	public static final String END_DATE = "xpath=//input[@id='start-date']";
	public static final String DYNAMIC_PAGE_SEARCH = "xpath=//label[text()='%s']//following-sibling::div//input";
	public static final String SEARCH_BUTTON = "xpath=//BUTTON[@type='submit' and contains(text(),'検索')]";
	public static final String CHECK_BOX_APPROVE = "xpath=//table[@class='table table-bordered table-striped table-sm text-nowrap table_editable text-center']//td[1]";
	public static final String SAVE_ARRANGE_JUDGE = "xpath=//button[contains(text(),'登録')]";
	public static final String POP_UP_CONFIRM = "xpath=//p[contains(text(),'採否の登録が完了しました')]";
}
