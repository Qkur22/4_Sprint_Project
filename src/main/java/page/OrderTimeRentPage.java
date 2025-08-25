package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderTimeRentPage {
    private WebDriver driver;

    public OrderTimeRentPage(WebDriver driver) {
        this.driver = driver;
    }

    // Поле ввода "Когда привезти самокат"
    public By date = By.xpath("//*[@id=\"root\"]//div[1]/div/input");

    // Поле "Срок аренды"
    public By rentalPeriod = By.xpath("//*[@id=\"root\"]//span");

    // Кнопка выбора аренды на два дня
    public By twoDaysRent = By.xpath("//*[@id=\"root\"]//div[2]/div[2]/div[2]/div[2]/div[2]");

    // Кнопка "Заказать"
    public By orderButton = By.xpath("//*[@id=\"root\"]//div[3]/button[2]");

    // Кнопка "Да" в окне подтверждения заказа
    public By agreedButton = By.xpath("//*[@id=\"root\"]//div[5]/div[2]/button[2]");

    //Кнопка "Посмотреть статус" в окне об успешном создании заказа
    public By buttonInSuccessfulOrderWindow = By.className("Order_NextButton__1_rCA");

    // Метод ввода данных в поле "Когда привезти самокат
    public void setDate (String MyDate){
        driver.findElement(date).sendKeys(MyDate);
    }

    // Метод выбора срока аренды в поле "Срок аренды"
    public void setRentalPeriod () {
        driver.findElement(rentalPeriod).click();
        driver.findElement(twoDaysRent).click();
    }

    // Метод нажатия на кнопку "Заказать"
    public void сlickOrderButton() {
        driver.findElement(orderButton).click();
    }

    // Метод нажатия на кнопку "Да" в окне подтверждения заказа
    public void сlickAgreedButton() {
        driver.findElement(agreedButton).click();
    }

    // Метод получения текста кнопки в окне об успешном создании заказа
    public String getTextButton() {
        String HeaderText = driver.findElement(buttonInSuccessfulOrderWindow).getText();
        return HeaderText;
    }
}
