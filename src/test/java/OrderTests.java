import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

@RunWith(Parameterized.class)
public class OrderTests extends BaseTest {

    private final String MyName;
    private final String MySurname;
    private final String MyAddress;
    private final String MyTelephone;
    private final String MyStation;
    private final String MyDate;

    public OrderTests (String MyName, String MySurname, String MyAddress, String MyTelephone, String MyStation,String MyDate){
        this.MyName = MyName;
        this.MySurname = MySurname;
        this.MyAddress = MyAddress;
        this.MyTelephone = MyTelephone;
        this.MyStation = MyStation;
        this.MyDate = MyDate;
    }

    @Parameterized.Parameters
    public static Object[][] getPersonalInfo() {
        return new Object[][] {
                { "Данил", "Козырев", "Барнаул", "12345678912", "Лубянка", "25.08.2025"},
                { "Иван", "Иванов", "Москва", "98765432198", "Бульвар Рокоссовского", "28.08.2025"},
        };
    }

    @Test
    public void OrderWithUpperButtonTest() {

        mainPage.openPage();
        mainPage.clickCookieButton();
        mainPage.clickUpperOrderButton();
        orderPage1st.pasteName(MyName);
        orderPage1st.pasteSurname(MySurname);
        orderPage1st.pasteAddress(MyAddress);
        orderPage1st.pasteTelephone(MyTelephone);
        orderPage1st.pasteStation(MyStation);
        orderPage1st.clickNextButton();
        orderPage2nd.SetDate(MyDate);
        orderPage2nd.SetRentalPeriod();
        orderPage2nd.ClickOrderButton();
        orderPage2nd.ClickAgreedButton();
        orderPage2nd.checkSuccessfulOrderWindow();
    }

    @Test
    public void OrderWithLowerButtonTest() {

        mainPage.openPage();
        mainPage.clickCookieButton();
        mainPage.clickLowerOrderButton();
        orderPage1st.pasteName(MyName);
        orderPage1st.pasteSurname(MySurname);
        orderPage1st.pasteAddress(MyAddress);
        orderPage1st.pasteTelephone(MyTelephone);
        orderPage1st.pasteStation(MyStation);
        orderPage1st.clickNextButton();
        orderPage2nd.SetDate(MyDate);
        orderPage2nd.SetRentalPeriod();
        orderPage2nd.ClickOrderButton();
        orderPage2nd.ClickAgreedButton();
        orderPage2nd.checkSuccessfulOrderWindow();
    }
}