import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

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
        OrderNamesEctPage.pasteName(MyName);
        OrderNamesEctPage.pasteSurname(MySurname);
        OrderNamesEctPage.pasteAddress(MyAddress);
        OrderNamesEctPage.pasteTelephone(MyTelephone);
        OrderNamesEctPage.pasteStation(MyStation);
        OrderNamesEctPage.clickNextButton();
        OrderTimeRentPage.setDate(MyDate);
        OrderTimeRentPage.setRentalPeriod();
        OrderTimeRentPage.сlickOrderButton();
        OrderTimeRentPage.сlickAgreedButton();
        String RightHeader = "Посмотреть статус";
        String ActualHeader = OrderTimeRentPage.getTextButton();
        assertEquals(RightHeader, ActualHeader);
    }

    @Test
    public void OrderWithLowerButtonTest() {

        mainPage.openPage();
        mainPage.clickCookieButton();
        mainPage.clickLowerOrderButton();
        OrderNamesEctPage.pasteName(MyName);
        OrderNamesEctPage.pasteSurname(MySurname);
        OrderNamesEctPage.pasteAddress(MyAddress);
        OrderNamesEctPage.pasteTelephone(MyTelephone);
        OrderNamesEctPage.pasteStation(MyStation);
        OrderNamesEctPage.clickNextButton();
        OrderTimeRentPage.setDate(MyDate);
        OrderTimeRentPage.setRentalPeriod();
        OrderTimeRentPage.сlickOrderButton();
        OrderTimeRentPage.сlickAgreedButton();
        String RightHeader = "Посмотреть статус";
        String ActualHeader = OrderTimeRentPage.getTextButton();
        assertEquals(RightHeader, ActualHeader);
    }
}