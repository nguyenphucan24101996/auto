package pageUIs.Happys.Admin;

public class ArrangePageUI {

	public static final String DYMANIC_FIELD_SEARCH = "xpath=//label[contains(text(),'%s')]//following-sibling::div//input";
	public static final String BUTTON_SEARCH = "xpath=//button[@type='submit' and @class='btn btn-primary']";
	public static final String BUTTON_ARRANGE = "xpath=//button[contains(text(),'配置')]";
	public static final String STAFF_ID_ARRANGE = "xpath=//strong[text()='配置するスタッフのスタッフNoを入力してください。']//following-sibling::input";
	public static final String STATUS_ARRANGE = "xpath=//strong[text()='配置ステータスを選択してください。']//following-sibling::select";
	public static final String BUTTON_VERIFY_STAFF = "xpath=//button[contains(text(),'スタッフ確認')]";
	public static final String BUTTON_ARRANGE_POPUP = "xpath=//button[contains(text(),'登録')]";

	
}
