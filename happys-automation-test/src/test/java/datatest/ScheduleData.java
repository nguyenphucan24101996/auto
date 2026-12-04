package datatest;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//import static common.SetupBrowser.server;

public class ScheduleData {
   /* tesst-qa01 */
//    public static final String orderNo = "42756-001";

    /* speedtest03 */
    public static final String orderNo = "42518-000";
 //   public static final String urlOrderList = server + "order/list";
  // static final String urlArrange = server + "arrange";
    /* tesst-qa01 */

//    public static final String startDate = "2023-06-05";
/* speedtest03 */
    public static final String startDate = "2023-12-12";

    //public static final String urlScheduleDay = server + "schedule/day";
   // public static final String urlScheduleStaff = server + "schedule/staff";

    public static final String staffId = "100001389";
    public static final String formattedDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
    public static final String requiredStaffMsg = "スタッフNoは必須です。";
    public static final String registerScheduleSuccessful = "登録が完了しました。";
    public static final String requiredDateMsg = "正しい形式の年月日（終了）を入力してください。";
    public static final String year = "2023";
    public static final String month = "06";
    public static final String date = "06";
    public static final String date1 = "01";
    public static final String date2 = "02";
    public static final String date3 = "03";
    public static final String date4 = "04";
    public static final String date5 = "05";
    public static final String date7 = "07";
    public static final String date_search = "2023-06-01";
    public static final String date_search1 = "2023/06/01";
    public static final String date_search_schedule_staff = "2023-06-06";
    public static final String month_data = year + "/" + month;
    public static final String yearmonthdate = year + "-" + month + "-" + date;
    public static final String note = "Note for testing";
    public static final int value_duplicate = Integer.parseInt(date5)-3;
    public static final String value_duplicate_convert = String.valueOf(value_duplicate);
}


