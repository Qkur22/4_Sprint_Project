import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FAQTests extends BaseTest {

    @Test
    public void RightAnswerFAQ1() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String RightAnswer = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";
        String ActualAnswer = mainPage.getTextFirstAnswer();
        assertEquals(RightAnswer, ActualAnswer);
    }

    @Test
    public void RightAnswerFAQ2() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String RightAnswer = "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.";
        String ActualAnswer = mainPage.getTextSecondAnswer();
        assertEquals(RightAnswer, ActualAnswer);
    }

    @Test
    public void RightAnswerFAQ3() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String RightAnswer = "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.";
        String ActualAnswer = mainPage.getTextThirdAnswer();
        assertEquals(RightAnswer, ActualAnswer);
    }

    @Test
    public void RightAnswerFAQ4() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String RightAnswer = "Только начиная с завтрашнего дня. Но скоро станем расторопнее.";
        String ActualAnswer = mainPage.getTextFourthAnswer();
        assertEquals(RightAnswer, ActualAnswer);
    }

    @Test
    public void RightAnswerFAQ5() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String RightAnswer = "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.";
        String ActualAnswer = mainPage.getTextFifthAnswer();
        assertEquals(RightAnswer, ActualAnswer);
    }

    @Test
    public void RightAnswerFAQ6() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String RightAnswer = "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.";
        String ActualAnswer = mainPage.getTextSixthAnswer();
        assertEquals(RightAnswer, ActualAnswer);
    }

    @Test
    public void RightAnswerFAQ7() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String RightAnswer = "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.";
        String ActualAnswer = mainPage.getTextSeventhAnswer();
        assertEquals(RightAnswer, ActualAnswer);
    }

    @Test
    public void RightAnswerFAQ8() {
        mainPage.openPage();
        mainPage.clickCookieButton();
        String RightAnswer = "Да, обязательно. Всем самокатов! И Москве, и Московской области.";
        String ActualAnswer = mainPage.getTextEightAnswer();
        assertEquals(RightAnswer, ActualAnswer);
    }
}
