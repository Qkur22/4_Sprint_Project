package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage2nd {
    private WebDriver driver;

    public OrderPage2nd(WebDriver driver) {
        this.driver = driver;
    }

    // Поле ввода "Когда привезти самокат"
    public By Date = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[1]/div[1]/div/input");

    // Поле "Срок аренды"
    public By RentalPeriod = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div/div[2]/span");

    // Кнопка выбора аренды на два дня
    public By TwoDaysRent = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[2]/div[2]");

    // Кнопка "Заказать"
    public By OrderButton = By.xpath("//*[@id=\"root\"]/div/div[2]/div[3]/button[2]");

    // Кнопка "Да" в окне подтверждения заказа
    public By AgreedButton = By.xpath("//*[@id=\"root\"]/div/div[2]/div[5]/div[2]/button[2]");

    // Кнопка "Посмотреть статус" в окне об успешном создании заказа (подразумевает наличие окна об успешном создании заказа)
    public By ButtonInSuccessfulOrderWindow = By.className("Order_NextButton__1_rCA");

    // Метод ввода данных в поле "Когда привезти самокат
    public void SetDate (String MyDate){
        driver.findElement(Date).sendKeys(MyDate);
    }

    // Метод выбора срока аренды в поле "Срок аренды"
    public void SetRentalPeriod () {
        driver.findElement(RentalPeriod).click();
        driver.findElement(TwoDaysRent).click();
    }

    // Метод нажатия на кнопку "Заказать"
    public void ClickOrderButton() {
        driver.findElement(OrderButton).click();
    }

    // Метод нажатия на кнопку "Да" в окне подтверждения заказа
    public void ClickAgreedButton() {
        driver.findElement(AgreedButton).click();
    }

    //Метод проверки наличия открытого окна об успешном создании заказа
    public void checkSuccessfulOrderWindow() {
        driver.findElement(ButtonInSuccessfulOrderWindow);
        System.out.println("Всплывающее окно с успешным созданием заказа обнаружено.");
    }
}
