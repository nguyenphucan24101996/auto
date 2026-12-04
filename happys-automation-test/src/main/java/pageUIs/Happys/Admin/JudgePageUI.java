package pageUIs.Happys.Admin;

public class JudgePageUI {

	public static final String DETAILS_LINK = "xpath=//td[text()='%s']//preceding-sibling::td//a";
	public static final String DYNAMIC_TEXTBOX_INDEX = "xpath=(//th[text()='%s']//following-sibling::td//input)[%s]";
	public static final String DYNAMIC_TEXTBOX_NOINDEX = "xpath=//th[text()='%s']//following-sibling::td//input";
	public static final String DYNAMIC_EMERGENCY_TEL = "xpath=//input[@id='%s']";
	public static final String FORM_USER_SITUATION = "xpath=//select[@id='form_user_situation']";
	public static final String FORM_USER_SITUATION_CHILD = "xpath=//select[@id='form_user_situation']//option";
	public static final String CHECKED_ID_CARD = "xpath=//select[@name='checked_id_card']";
	public static final String DYNAMIC_CHECKBOX = "xpath=//th[text()='%s']//following-sibling::td//input";
	public static final String SUBMIT_BUTTON = "xpath=//button[@id='save-data']";
	public static final String APPROVE_BUTTON = "xpath=//button[@Id='identification']";
	public static final String MOVIE_CHECK_DATE = "xpath=//th[text()='動画閲覧状況']";
	public static final String ALTERT_SUCCESS = "xpath=//div[@class='alert alert-success']";;

}
