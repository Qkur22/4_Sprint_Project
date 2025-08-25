import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FAQTests extends BaseTest {

    private final int AnswerNumber;
    private final String RightAnswer;

    public FAQTests (int AnswerNumber, String RightAnswer)  {
        this.AnswerNumber = AnswerNumber;
        this.RightAnswer = RightAnswer;
    }

    @Parameterized.Parameters
    public static Object[][] getRightAnswers() {
        return new Object[][] {
                { 1,  "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                { 2, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                { 3, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
                { 4, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
                { 5, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},
                { 6, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
                { 7, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."},
                { 8, "Да, обязательно. Всем самокатов! И Москве, и Московской области."},
        };
    }

    @Test
    public void RightHowMuchCostAnswerTest() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String ActualText="";

        if (AnswerNumber == 1) {
            ActualText = mainPage.getTextHowMuchCostAnswer();
        } else if (AnswerNumber == 2) {
            ActualText = mainPage.getTextIWantManyAnswer();
        } else if (AnswerNumber == 3) {
            ActualText = mainPage.getTextHowCountAnswer();
        } else if (AnswerNumber == 4){
            ActualText = mainPage.getTextTodayOrderAnswer();
        } else if (AnswerNumber == 5) {
            ActualText = mainPage.getTextExtendOrderAnswer();
        } else if (AnswerNumber == 6) {
            ActualText = mainPage.getTextChargerAnswer();
        } else if (AnswerNumber == 7) {
            ActualText = mainPage.getTextCanselOrderAnswer();
        } else if (AnswerNumber == 8) {
            ActualText = mainPage.getTextBeyondMkadAnswer();
        }

        assertEquals(RightAnswer, ActualText);
    }

    }
