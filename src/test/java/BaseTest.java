import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import page.MainPage;
import page.OrderNamesEctPage;
import page.OrderTimeRentPage;

public class BaseTest {
    WebDriver driver;
    MainPage mainPage;
    OrderNamesEctPage OrderNamesEctPage;
    OrderTimeRentPage OrderTimeRentPage;

    @Before
    public void startUp() {
//        WebDriverManager.chromedriver();
//        driver = new ChromeDriver();
        WebDriverManager.firefoxdriver();
        driver = new FirefoxDriver();
        mainPage = new MainPage(driver);
        OrderNamesEctPage = new OrderNamesEctPage(driver);
        OrderTimeRentPage = new OrderTimeRentPage(driver);
    }
    @After
    public void teardown () {
        driver.quit();
    }
}
