package praktikum;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import praktikum.pages.MainPage;
import praktikum.pages.LoginPage;
import praktikum.pages.ProfilePage;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected ApiSteps apiSteps;
    protected MainPage mainPage;
    protected LoginPage loginPage;
    protected ProfilePage profilePage;

    @Before
    public void setUp() {
        // Получаем имя браузера из системного свойства (по умолчанию chrome)
        String browser = System.getProperty("browser", "chrome").toLowerCase();

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "yandex":
                // Яндекс.Браузер основан на Chromium, используем ChromeDriver
                WebDriverManager.chromedriver().setup();
                ChromeOptions yandexOptions = new ChromeOptions();
                // Указываем путь к исполняемому файлу Яндекс.Браузера (для Windows)
                yandexOptions.setBinary("C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe");
                driver = new ChromeDriver(yandexOptions);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        apiSteps = new ApiSteps();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}