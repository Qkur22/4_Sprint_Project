package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {
    private WebDriver driver;
    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Метод открытия страницы
    public void openPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }
    // Кнопка принятия куки
    public By cookieButton = By.className("App_CookieButton__3cvqF");

    // Верхняя кнопка "Заказать"
    public By upperOrderButton = By.xpath("//*[@id=\"root\"]/div/div/div[1]/div[2]/button[1]");

    // Нижняя кнопка "Заказать"
    public By lowerOrderButton = By.xpath("//*[@id=\"root\"]/div/div/div[4]/div[2]/div[5]/button");

    // FAQ-1 "Сколько это стоит? И как оплатить?"
    public By howMuchCostQuestion = By.id("accordion__heading-0");

    // Ответ FAQ-1
    public By howMuchCostAnswer = By.xpath("//*[@id=\"accordion__panel-0\"]/p");

    // FAQ-2 "Хочу сразу несколько самокатов! Так можно?"
    public By iWantManyQuestion = By.id("accordion__heading-1");

    // Ответ FAQ-2
    public By iWantManyAnswer = By.xpath("//*[@id=\"accordion__panel-1\"]/p");

    // FAQ-3 "Как рассчитывается время аренды?"
    public By howCountQuestion = By.id("accordion__heading-2");

    // Ответ FAQ-3
    public By howCountAnswer = By.xpath("//*[@id=\"accordion__panel-2\"]/p");

    // FAQ-4 "Можно ли заказать самокат прямо на сегодня?"
    public By todayOrderQuestion = By.id("accordion__heading-3");

    // Ответ FAQ-4
    public By todayOrderAnswer = By.xpath("//*[@id=\"accordion__panel-3\"]/p");

    // FAQ-5 "Можно ли продлить заказ или вернуть самокат раньше?"
    public By extendOrderQuestion = By.id("accordion__heading-4");

    // Ответ FAQ-5
    public By extendOrderAnswer = By.xpath("//*[@id=\"accordion__panel-4\"]/p");

    // FAQ-6 "Вы привозите зарядку вместе с самокатом?"
    public By chargerQuestion = By.id("accordion__heading-5");

    // Ответ FAQ-6
    public By chargerAnswer = By.xpath("//*[@id=\"accordion__panel-5\"]/p");

    // FAQ-7 "Можно ли отменить заказ?"
    public By canselOrderQuestion = By.id("accordion__heading-6");

    // Ответ FAQ-7
    public By canselOrderAnswer = By.xpath("//*[@id=\"accordion__panel-6\"]/p");

    // FAQ-8 "Я живу за МКАДом, привезёте?"
    public By beyondMkadQuestion = By.id("accordion__heading-7");

    // Ответ FAQ-8
    public By beyondMkadAnswer = By.xpath("//*[@id=\"accordion__panel-7\"]/p");

    // Метод нажатия кнопки принятия куки
    public void clickCookieButton() {
        driver.findElement(cookieButton).click();
    }
    // Метод нажатия верхней кнопки "Заказать"
    public void clickUpperOrderButton() {
        driver.findElement(upperOrderButton).click();
    }
    // Метод нажатия нижней кнопки "Заказать"
    public void clickLowerOrderButton() {
        driver.findElement(lowerOrderButton).click();
    }

    // Метод получения текста из ответа FAQ-1
    public String getTextHowMuchCostAnswer() {
        driver.findElement(howMuchCostQuestion).click();
        String AnswerText = driver.findElement(howMuchCostAnswer).getText();
        return AnswerText;
    }

    // Метод получения текста из ответа FAQ-2
    public String getTextIWantManyAnswer() {
        driver.findElement(iWantManyQuestion).click();
        String AnswerText = driver.findElement(iWantManyAnswer).getText();
        return AnswerText;
    }

    // Метод получения текста из ответа FAQ-3
    public String getTextHowCountAnswer() {
        driver.findElement(howCountQuestion).click();
        String AnswerText = driver.findElement(howCountAnswer).getText();
        return AnswerText;
    }

    // Метод получения текста из ответа FAQ-4
    public String getTextTodayOrderAnswer() {
        driver.findElement(todayOrderQuestion).click();
        String AnswerText = driver.findElement(todayOrderAnswer).getText();
        return AnswerText;
    }

    // Метод получения текста из ответа FAQ-5
    public String getTextExtendOrderAnswer() {
        driver.findElement(extendOrderQuestion).click();
        String AnswerText = driver.findElement(extendOrderAnswer).getText();
        return AnswerText;
    }

    // Метод получения текста из ответа FAQ-6
    public String getTextChargerAnswer() {
        driver.findElement(chargerQuestion).click();
        String AnswerText = driver.findElement(chargerAnswer).getText();
        return AnswerText;
    }

    // Метод получения текста из ответа FAQ-7
    public String getTextCanselOrderAnswer() {
        driver.findElement(canselOrderQuestion).click();
        String AnswerText = driver.findElement(canselOrderAnswer).getText();
        return AnswerText;
    }

    // Метод получения текста из ответа FAQ-8
    public String getTextBeyondMkadAnswer() {
        driver.findElement(beyondMkadQuestion).click();
        String AnswerText = driver.findElement(beyondMkadAnswer).getText();
        return AnswerText;
    }
}