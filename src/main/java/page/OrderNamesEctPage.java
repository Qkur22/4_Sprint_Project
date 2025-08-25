package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderNamesEctPage {
    private WebDriver driver;

    public OrderNamesEctPage(WebDriver driver) {
        this.driver = driver;
    }

    // Поле "Имя"
    public By name = By.xpath("//*[@id=\"root\"]//div[2]/div[1]/input");

    // Поле "Фамилия"
    public By surname = By.xpath("//*[@id=\"root\"]//div[2]/input");

    // Поле "Адрес"
    public By address = By.xpath("//*[@id=\"root\"]//div[3]/input");

    // Поле "Станция метро"
    //public By Station = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[5]/input");
    public By station = By.xpath("//*[@id=\"root\"]//div[4]//input");
    // Поле "Номер телефона"
    public By telephone = By.xpath("//*[@id=\"root\"]//div[5]/input");

    // Кнопка "Далее"
    public By nextButton = By.xpath("//*[@id=\"root\"]//div[2]/div[3]/button");

    //Выбор станции метро из выпадающего списка
    public By stationList = By.xpath("//div[@class='select-search__select']");

    // Метод ввода данных в поле "Имя"
    public void pasteName(String MyName) {
        driver.findElement(name).sendKeys(MyName);
    }

    // Метод ввода данных в поле "Фамилия"
    public void pasteSurname(String MySurname) {
        driver.findElement(surname).sendKeys(MySurname);
    }

    // Метод ввода данных в поле "Адрес"
    public void pasteAddress(String MyAddress) {
        driver.findElement(address).sendKeys(MyAddress);
    }

    // Метод выбора станции в поле "Станция метро"
    public void pasteStation(String MyStation) {
        driver.findElement(station).sendKeys(MyStation);
        driver.findElement(stationList).click();
    }

    // Метод ввода данных в поле "Номер телефона"
    public void pasteTelephone(String MyTelephone) {
        driver.findElement(telephone).sendKeys(MyTelephone);
    }

    // Метод нажатия на кнопку "Далее"
    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }
}