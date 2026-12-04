package pageUIs.Happys.Admin;

public class WageImmediatelySupplyPageUI {

	public static final String DYMANIC_FIELD_SEARCH = "xpath=//label[contains(text(),'%s')]//following-sibling::div//input";
	public static final String SEARCH_BUTTON = "xpath=//button[@type='submit' and @class='btn btn-primary']";
	public static final String CHECKBOX = "xpath=//table[@class='table table-bordered table-striped table-sm text-nowrap']//following-sibling::tbody/tr//td//input[@type='checkbox']";
	public static final String CALCULATION_WAVE_BUTTON = "xpath=//button[contains(text(),'賃金計算')]";
	public static final String TEXT_COMFIRM_POPUP= "xpath=//strong[text()='賃金計算を実行します。よろしいですか？']";
	public static final String OK_BUTTON= "xpath=//button[text()='OK']";

}
