import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FAQTests extends BaseTest {

    private final int answerNumber;
    private final String rightAnswer;

    public FAQTests (int answerNumber, String rightAnswer)  {
        this.answerNumber = answerNumber;
        this.rightAnswer = rightAnswer;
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
    public void rightHowMuchCostAnswerTest() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String actualText="";

        if (answerNumber == 1) {
            actualText = mainPage.getTextHowMuchCostAnswer();
        } else if (answerNumber == 2) {
            actualText = mainPage.getTextIWantManyAnswer();
        } else if (answerNumber == 3) {
            actualText = mainPage.getTextHowCountAnswer();
        } else if (answerNumber == 4){
            actualText = mainPage.getTextTodayOrderAnswer();
        } else if (answerNumber == 5) {
            actualText = mainPage.getTextExtendOrderAnswer();
        } else if (answerNumber == 6) {
            actualText = mainPage.getTextChargerAnswer();
        } else if (answerNumber == 7) {
            actualText = mainPage.getTextCanselOrderAnswer();
        } else if (answerNumber == 8) {
            actualText = mainPage.getTextBeyondMkadAnswer();
        }

        assertEquals(rightAnswer, actualText);
    }

    }
