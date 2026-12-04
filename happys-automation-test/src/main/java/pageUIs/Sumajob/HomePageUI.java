package pageUIs.Sumajob;

public class HomePageUI {

    public static final String LOGIN_LINK = "xpath=//button[text()='ログイン']";
    public static final String FIELD_CITY = "xpath=//div[@id='mui-component-select-pref_id']";
    public static final String DROPDOWN_CITY = "xpath=//div[@id='mui-component-select-pref_id']//ancestor::div//following-sibling::div//ul//li";
    public static final String DYNAMIC_DATE = "xpath=(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-fullWidth border mui-outline-input css-9mxej0'])[%s]//input";
    public static final String SEARCH_END_DATE = "xpath=//span[text()='~']//following-sibling::div//input";
    public static final String SEARCH_START_DATE = "xpath=//span[text()='~']//preceding-sibling::div//input";
    public static final String SEARCH_BUTTON = "xpath=//button[text()='検索']";
    public static final String NOTE_OF_ORDER = "xpath=//p[text()='%s']";
    public static final String APPLY_BUTTON = "xpath=//button[text()='応募する']";
    public static final String BUTTON_CONFIRM = "xpath=//span[text()='確認しました']";
    public static final String BUTTON_SUBMIT = "xpath=//div[@class='MuiDialogContent-root css-1ty026z']//following-sibling::div//button[text()='応募する']";
    public static final String BUTTON_LOAD_MORE = "xpath=//button[text()='もっと見る']";
    public static final String TEXTBOX_SEARCH = "xpath=//input[@name='freeword']";
    public static final String POPUP_CONFIRM_NOTI = "xpath=//div[@aria-describedby='alert-dialog-description']";
    public static final String BUTTON_CONFIRM_NOTI = "xpath=//button[text()='設定する']";

}
