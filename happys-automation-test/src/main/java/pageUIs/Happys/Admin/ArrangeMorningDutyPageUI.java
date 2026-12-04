package pageUIs.Happys.Admin;

public class ArrangeMorningDutyPageUI {

	public static final String DYNAMIC_PAGE_SEARCH = "xpath=//label[contains(text(),'%s')]//following-sibling::div//input";
	public static final String SEARCH_BUTTON = "xpath=//BUTTON[@type='submit' and contains(text(),'検索')]";
	public static final String CHECK_BOX_ATTEND = "xpath=(//input[@type='checkbox'])[1]";
	public static final String SAVE_CHANGE = "xpath=//button[contains(text(),'変更内容を保存')]";
    public static final String OK_BUTTON = "xpath=//button[@type='button' and contains(text(),'OK')]";
}
