import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import page.MainPage;
import page.OrderPage1st;
import page.OrderPage2nd;

public class BaseTest {
    WebDriver driver;
    MainPage mainPage;
    OrderPage1st orderPage1st;
    OrderPage2nd orderPage2nd;

    @Before
    public void startUp() {
        WebDriverManager.chromedriver();
        driver = new ChromeDriver();
//        WebDriverManager.firefoxdriver();
//        driver = new FirefoxDriver();
        mainPage = new MainPage(driver);
        orderPage1st = new OrderPage1st(driver);
        orderPage2nd = new OrderPage2nd(driver);
    }
    @After
    public void teardown () {
        driver.quit();
    }
}
