package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage1st {
    private WebDriver driver;

    public OrderPage1st(WebDriver driver) {
        this.driver = driver;
    }

    // Поле "Имя"
    public By Name = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[1]/input");

    // Поле "Фамилия"
    public By Surname = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/input");

    // Поле "Адрес"
    public By Address = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[3]/input");

    // Поле "Станция метро"
    //public By Station = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[5]/input");
    public By Station = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[4]/div/div/input");
    // Поле "Номер телефона"
    public By Telephone = By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[5]/input");

    // Кнопка "Далее"
    public By NextButton = By.xpath("//*[@id=\"root\"]/div/div[2]/div[3]/button");

    // Метод ввода данных в поле "Имя"
    public void pasteName(String MyName) {
        driver.findElement(Name).sendKeys(MyName);
    }

    // Метод ввода данных в поле "Фамилия"
    public void pasteSurname(String MySurname) {
        driver.findElement(Surname).sendKeys(MySurname);
    }

    // Метод ввода данных в поле "Адрес"
    public void pasteAddress(String MyAddress) {
        driver.findElement(Address).sendKeys(MyAddress);
    }

    // Метод выбора станции в поле "Станция метро"
    public void pasteStation(String MyStation) {
        driver.findElement(Station).sendKeys(MyStation);
        driver.findElement(By.xpath("//div[@class='select-search__select']")).click();
    }

    // Метод ввода данных в поле "Номер телефона"
    public void pasteTelephone(String MyTelephone) {
        driver.findElement(Telephone).sendKeys(MyTelephone);
    }

    // Метод нажатия на кнопку "Далее"
    public void clickNextButton() {
        driver.findElement(NextButton).click();
    }
}