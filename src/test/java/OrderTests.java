import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class OrderTests extends BaseTest {

    private final String myName;
    private final String mySurname;
    private final String myAddress;
    private final String myTelephone;
    private final String myStation;
    private final String myDate;

    public OrderTests (String myName, String mySurname, String myAddress, String myTelephone, String myStation,String myDate){
        this.myName = myName;
        this.mySurname = mySurname;
        this.myAddress = myAddress;
        this.myTelephone = myTelephone;
        this.myStation = myStation;
        this.myDate = myDate;
    }

    @Parameterized.Parameters
    public static Object[][] getPersonalInfo() {
        return new Object[][] {
                { "Данил", "Козырев", "Барнаул", "12345678912", "Лубянка", "25.08.2025"},
                { "Иван", "Иванов", "Москва", "98765432198", "Бульвар Рокоссовского", "28.08.2025"},
        };
    }

    @Test
    public void orderWithUpperButtonTest() {

        mainPage.openPage();
        mainPage.clickCookieButton();
        mainPage.clickUpperOrderButton();
        OrderNamesEctPage.pasteName(myName);
        OrderNamesEctPage.pasteSurname(mySurname);
        OrderNamesEctPage.pasteAddress(myAddress);
        OrderNamesEctPage.pasteTelephone(myTelephone);
        OrderNamesEctPage.pasteStation(myStation);
        OrderNamesEctPage.clickNextButton();
        OrderTimeRentPage.setDate(myDate);
        OrderTimeRentPage.setRentalPeriod();
        OrderTimeRentPage.сlickOrderButton();
        OrderTimeRentPage.сlickAgreedButton();
        String RightHeader = "Посмотреть статус";
        String ActualHeader = OrderTimeRentPage.getTextButton();
        assertEquals(RightHeader, ActualHeader);
    }

    @Test
    public void orderWithLowerButtonTest() {

        mainPage.openPage();
        mainPage.clickCookieButton();
        mainPage.clickLowerOrderButton();
        OrderNamesEctPage.pasteName(myName);
        OrderNamesEctPage.pasteSurname(mySurname);
        OrderNamesEctPage.pasteAddress(myAddress);
        OrderNamesEctPage.pasteTelephone(myTelephone);
        OrderNamesEctPage.pasteStation(myStation);
        OrderNamesEctPage.clickNextButton();
        OrderTimeRentPage.setDate(myDate);
        OrderTimeRentPage.setRentalPeriod();
        OrderTimeRentPage.сlickOrderButton();
        OrderTimeRentPage.сlickAgreedButton();
        String RightHeader = "Посмотреть статус";
        String ActualHeader = OrderTimeRentPage.getTextButton();
        assertEquals(RightHeader, ActualHeader);
    }
}