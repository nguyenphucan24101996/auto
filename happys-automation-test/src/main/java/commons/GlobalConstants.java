package commons;

import java.text.SimpleDateFormat;
import java.util.Date;

public class GlobalConstants {
    public static final String PROJECT_PATH = System.getProperty("user.dir");
    public static final String JAVA_VERSION = System.getProperty("java.version");

    //biến dùng chung staff information
    public static final String phonenum = "092";
    public static final String tail_email = "@kozo-japan.com";
    public static final String password = "Auto123";
    public static final String happysid = "kozo_maihtq";
    public static final String happyspassword = "Auto123";
    public static final String toDay = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
    public static final String emergencytel = "090-6544-8888";
    public static final String year = "2000";
    public static final String month = "10";
    public static final String date = "01";
    public static final String birthday = year + month + date;
    public static final String zipcode = "111-1234";
    public static final String address1 = "Address 1";
    public static final String address2 = "Address 2";
    public static final String line = "Line 1";
    public static final String station = "最寄駅 Tokyo";
    public static final String name = "Auto";
    public static final String surname = "スミ";
    public static final String firstname = "ワタル";
    public static final String lastname = "Create";
    public static final String schoolname = "School name";
    public static final String emergencyname = "Name";
    public static final String bankcode = "1234";
    public static final String bankbranchcode = "123";
    public static final String accountcode = "1021311";
    public static final String bankcodeimme = "9900";
    public static final String bankbranchcodeimme = "648";
    public static final String accountcodeime = "1234567";
    public static final String addressupdate = "304 Street My Hour";
    public static final String street = "路線 No 1";
    //    public static final String clientNo = "3783-000";
    public static final String clientNo = "5152-000"; // test-qa03
//    public static final String clientNo = "4579-000"; // test-qa01
//    public static final String clientNo = "5674-000"; // speedtest-qa03
//    public static final String clientNo = "3823-000";

    // Sever
//    public static final String severhappys = "speedtest-happys03";
        public static final String severhappys = "test-qa03-happys";
//    public static final String seversumajob = "speedtest-web03";
        public static final String seversumajob = "test-qa03-web";
    public static final String URL_HAPPYS = "https://" + severhappys + ".sumajob.com/";
    public static final String URL_JUDGE = "https://" + severhappys + "-happys.sumajob.com/judge";
    public static final String registerLink = "https://" + seversumajob + ".sumajob.com/info/registagree1";
    public static final String arrangelink = "https://" + severhappys + ".sumajob.com/arrange";
    public static final String attendinputlink = "https://" + severhappys + ".sumajob.com/attend/input";
    public static final String waveweeksupplylink = "https://" + severhappys + ".sumajob.com/wage/weeksupply";
    public static final String WAGE_IMMEDIATELY_LINK = "https://" + severhappys + ".sumajob.com/wage/immediatelysupply";
    public static final String WAVEMONTHSUPPLY_LINK = "https://" + severhappys + ".sumajob.com/wage/monthsupply";
    public static final String WAVECASHSUPPLY_LINK = "https://" + severhappys + ".sumajob.com/wage/cashsupply";
    public static final String TRANSFER_REQUEST_LINK = "https://" + severhappys + ".sumajob.com/transfer-request";

    public static final String FIRMBANKING_LINK = "https://" + severhappys + ".sumajob.com/firm-banking/export";
    public static final String BILLINGCALC_LINK = "https://" + severhappys + ".sumajob.com/billing/calc";
    public static final String BILLING_EXPORT_LINK = "https://" + severhappys + ".sumajob.com/billing/export";
    public static final String ORDER_CREATE_LINK = "https://" + severhappys + ".sumajob.com/order/create";
    public static final String SUMAJOB_LINK = "https://" + seversumajob + ".sumajob.com/";
    public static final String JOB_APPLY = "https://" + seversumajob + ".sumajob.com/jobapply";
    public static final String ARRANGE_JUDGE_LINK = "https://" + severhappys + ".sumajob.com/arrange/judge";
    public static final String stafflistlink = "https://" + severhappys + ".sumajob.com/staff/list";
   // public static final String DEFAULT_ORDER_COPY = "https://" + severhappys + ".sumajob.com/order/1183736/shift_pattern/show"; //speedtest03
//    public static final String DEFAULT_ORDER_COPY = "https://" + severhappys + ".sumajob.com/order/1210080/shift_pattern/show"; //speedtest03
//    public static final String DEFAULT_ORDER_COPY = "https://" + severhappys + ".sumajob.com/order/708415/shift_pattern/show"; //test-qa01
    public static final String DEFAULT_ORDER_COPY = "https://" + severhappys + ".sumajob.com/order/1185409/shift_pattern/show"; // test-qa03

    //======================SUMAJOBLINK=============//
    public static final String JOBRESULT_LINK = "https://" + seversumajob + ".sumajob.com/jobresult/employ";

    public static final String ARRANGE_MORNINGDUTY_LINK = "https://" + severhappys + ".sumajob.com/arrange/morningduty";
    //======================DATA CREATE ORDER==============================//
//    public static final String value_organization = "(4738) テスト-4738";
//    public static final String value_organization = "(4653) テスト-4653";
     public static final String value_organization = "(12511) [Kozocom][MaiHTQ] Organization"; // test-qa03
//     public static final String value_organization = "(10241) Anh 1"; // test-qa01


//    public static final String value_spot = "(57702) HAPPYS_D-976 北海道";
//    public static final String value_spot1 = "(57702) HAPPYS_D-976 テスト-57702 1-1-1 090-6554-5225";// test-qa03
    public static final String value_spot1 = "(205127) Spot2 愛知県 名古屋市東区 赤塚町";// test-qa03
//    public static final String value_spot1 = "(69208) [Kozocom][AnhTTP]/Testing_Client Name 北海道 ";// test-qa01


//        public static final String value_spot = "(56669) 札幌三条青果株式会社 北海道札幌市東区北42条 南北線　麻生駅";
//     public static final String value_spot = "(69268) [Kozo] Mai Spot 北海道";// test-qa01
     public static final String value_spot = "(205123) [Kozo] Mai Spot 北海道";// test-qa03
    public static final String value_business = "物流業務（検品・仕分け・組立て・ピッキング・DM発送）";


    //speedtest03
//    public static final String value_organization = "(12761) [Kozo] MaiHTQ5905"; //speedtest03
//    public static final String value_spot1 = "(205319) [Kozo] MaiHTQ 1505 北海道";//speedtest03
//    public static final String value_spot = "(205318) [Kozo] MaiHTQ3859 北海道";//speedtest03
}

