package pageUIs.Happys.Admin;

import commons.GlobalConstants;

public class OrderPageUI {

	public static final String BUTTON_COPY = "xpath=//a[text()='新規登録']//following-sibling::a[text()='枝番コピー']";
	public static final String RECEIVED_ORDER_DATE = "xpath=//input[@name='received_order_date']";
	public static final String ORDER_MANAGEMENT_SYSTEM = "xpath=//input[@name='is_order_management_system_not_changed']";
	public static final String RECEIVED_ORDER_CLASS = "xpath=//select[@name='received_order_class']";
	public static final String RECRUITMENT_TYPE = "xpath=//select[@name='recruitment_type']";
	public static final String BUTTON_CREATE_ORDER = "xpath=//input[@value='登録']";
	public static final String WORKING_DAY1 = "xpath=//input[@id='working_day1']";
	public static final String MAIN_ID = "xpath=//input[@name='main_id']";
	public static final String SUB_ID = "xpath=//input[@name='sub_id']";
	public static final String STAFF_NO_FIELD = "xpath=//label[text()='スタッフNo.']";
    public static final String FIELD_CLIENT = "xpath=//a[@class='btn-search-client text-info']";
    public static final String ORGANIZATION = "xpath=//a[contains(text(),'組織No.*')]//ancestor::label//following-sibling::div//span[@id='select2-organization_id-container']";
    public static final String FIELD_SPOT = "xpath=//a[contains(text(),'現場No.*')]";

    public static final String VALUE_ORGANIZATION = "xpath=//ul//li[text()='"+ GlobalConstants.value_organization+"']";
    public static final String SPOT = "xpath=//span[@id='select2-spot_id-container']//following-sibling::span";
    public static final String VALUE_SPOT = "xpath=//ul//li[text()='"+GlobalConstants.value_spot+"']";
    public static final String BUSINESS = "xpath=//label[contains(text(),'業務No.*')]//following-sibling::div";
    public static final String VALUE_BUSINESS = "xpath=//ul//li[text()='"+GlobalConstants.value_business+"']";
    public static final String NOTE = "xpath=//label[text()='業務詳細*']//following-sibling::div//input";
    public static final String SAVE_WHEN_CREATE = "xpath=//input[@value='登録']";
    public static final String SHIFT_PATTERN_LINK = "xpath=//div[@class='table-responsive']//a[text()='新規登録']";
    public static final String ACCEPTANCE_START_DATE = "xpath=//label[contains(text(),'受入開始日')]//following-sibling::div//input";
    public static final String TAB_1_SUB_1= "xpath=//a[contains(text(),'勤務条件1')]";
    public static final String SEARCH_CLIENT = "xpath=//input[@id='client_name']";
    public static final String POP_UP_CLIENT = "xpath=//div[@class='modal-content']";
    public static final String BUTTON_SEARCH_CLIENT = "xpath=//button[@id='button-search_client_name']";
    public static final String BUTTON_CHOOSE_CLIENT = "xpath=//a[@class='select_search_client']";
    public static final String SHIFT = "xpath=//label[text()='勤務体系名']//following-sibling::div//select";
    public static final String START_TIME1 = "xpath=//input[@id='start_time_1']";
    public static final String END_TIME1 = "xpath=//input[@id='end_time_1']";
    public static final String PLACED_PERSONS = "xpath=//input[@name='placed_persons']";
    public static final String SAVE_SHIFT = "xpath=//button[@id='calculation']";
    
    //---------------------------------- PRICE -------------------------------------\\
    public static final String TAB_PRICE = "xpath=//a[text()='基本単価']";
    public static final String DETAILS_PRICE = "xpath=//a[text()='編集']";
    public static final String DYNAMIC_PRICE = "xpath=//label[text()='%s']//following-sibling::div//input";
    public static final String SAVE_PRICE = "xpath=//button[@id='price_calc']";
    public static final String SUPPLY_BASICS_UNIT_PRICE = "xpath=//input[@id='supply_basics_unit_price']";
	public static final String CLAIM_BASICS_UNIT_PRICE = "xpath=//input[@id='claim_basics_unit_price']";
	
	//------------------------------------ Note --------------------------------//
	public static final String NOTE_TAB = "xpath=//a[text()='備考']";
	public static final String DYNAMIC_NOTE = "xpath=//td[text()='%s']//following-sibling::td//textarea";
	public static final String SAVE_NOTE_BUTTON = "xpath=//div[@class='table-responsive']//following::div//input[@value='登録']";
	public static final String NOTE_12 = "xpath=//textarea[@name='note12']";
    public static final String MESSAGE_CREATE_ORDER_SUCCESSFUL = "xpath=//div[@id='content']//main//div[@class='alert alert-success']" ;
    public static final String change_employment = "xpath=//button[text()='就業日']";

    public static final String working_date2 = "xpath=//input[@id='working_day2']";

    public static final String mon_day = "xpath=//label[@for='monday_flag']";

    public static final String shift_work_flag = "xpath=//label[@for='shift_work_flag']";
}
