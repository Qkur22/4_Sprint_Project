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
    public By cookieButton = By.xpath("//*[@id=\"rcc-confirm-button\"]");

    // Верхняя кнопка "Заказать"
    public By upperOrderButton = By.xpath("//*[@id=\"root\"]/div/div/div[1]/div[2]/button[1]");

    // Нижняя кнопка "Заказать"
    public By lowerOrderButton = By.xpath("//*[@id=\"root\"]/div/div/div[4]/div[2]/div[5]/button");

    // FAQ-1 "Сколько это стоит? И как оплатить?"
    public By firstQuestion = By.id("accordion__heading-0");

    // Ответ FAQ-1
    public By firstAnswer = By.xpath("//*[@id=\"accordion__panel-0\"]/p");

    // FAQ-2 "Хочу сразу несколько самокатов! Так можно?"
    public By secondQuestion = By.id("accordion__heading-1");

    // Ответ FAQ-2
    public By secondAnswer = By.xpath("//*[@id=\"accordion__panel-1\"]/p");

    // FAQ-3 "Как рассчитывается время аренды?"
    public By thirdQuestion = By.id("accordion__heading-2");

    // Ответ FAQ-3
    public By thirdAnswer = By.xpath("//*[@id=\"accordion__panel-2\"]/p");

    // FAQ-4 "Можно ли заказать самокат прямо на сегодня?"
    public By fourthQuestion = By.id("accordion__heading-3");

    // Ответ FAQ-4
    public By fourthAnswer = By.xpath("//*[@id=\"accordion__panel-3\"]/p");

    // FAQ-5 "Можно ли продлить заказ или вернуть самокат раньше?"
    public By fifthQuestion = By.id("accordion__heading-4");

    // Ответ FAQ-5
    public By fifthAnswer = By.xpath("//*[@id=\"accordion__panel-4\"]/p");

    // FAQ-6 "Вы привозите зарядку вместе с самокатом?"
    public By sixthQuestion = By.id("accordion__heading-5");

    // Ответ FAQ-6
    public By sixthAnswer = By.xpath("//*[@id=\"accordion__panel-5\"]/p");

    // FAQ-7 "Можно ли отменить заказ?"
    public By seventhQuestion = By.id("accordion__heading-6");

    // Ответ FAQ-7
    public By seventhAnswer = By.xpath("//*[@id=\"accordion__panel-6\"]/p");

    // FAQ-8 "Я живу за МКАДом, привезёте?"
    public By eightQuestion = By.id("accordion__heading-7");

    // Ответ FAQ-8
    public By eightAnswer = By.xpath("//*[@id=\"accordion__panel-7\"]/p");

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
    public String getTextFirstAnswer() {
        driver.findElement(firstQuestion).click();
        String firstAnswerText = driver.findElement(firstAnswer).getText();
        return firstAnswerText;
    }

    // Метод получения текста из ответа FAQ-2
    public String getTextSecondAnswer() {
        driver.findElement(secondQuestion).click();
        String secondAnswerText = driver.findElement(secondAnswer).getText();
        return secondAnswerText;
    }

    // Метод получения текста из ответа FAQ-3
    public String getTextThirdAnswer() {
        driver.findElement(thirdQuestion).click();
        String thirdAnswerText = driver.findElement(thirdAnswer).getText();
        return thirdAnswerText;
    }

    // Метод получения текста из ответа FAQ-4
    public String getTextFourthAnswer() {
        driver.findElement(fourthQuestion).click();
        String fourthAnswerText = driver.findElement(fourthAnswer).getText();
        return fourthAnswerText;
    }

    // Метод получения текста из ответа FAQ-5
    public String getTextFifthAnswer() {
        driver.findElement(fifthQuestion).click();
        String fifthAnswerText = driver.findElement(fifthAnswer).getText();
        return fifthAnswerText;
    }

    // Метод получения текста из ответа FAQ-6
    public String getTextSixthAnswer() {
        driver.findElement(sixthQuestion).click();
        String sixthAnswerText = driver.findElement(sixthAnswer).getText();
        return sixthAnswerText;
    }

    // Метод получения текста из ответа FAQ-7
    public String getTextSeventhAnswer() {
        driver.findElement(seventhQuestion).click();
        String seventhAnswerText = driver.findElement(seventhAnswer).getText();
        return seventhAnswerText;
    }

    // Метод получения текста из ответа FAQ-8
    public String getTextEightAnswer() {
        driver.findElement(eightQuestion).click();
        String eightAnswerText = driver.findElement(eightAnswer).getText();
        return eightAnswerText;
    }
}


