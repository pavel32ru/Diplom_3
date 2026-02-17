package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class MainPage extends BasePage {
    private final Header header;

    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By constructorHeader = By.xpath(".//h1[text()='Соберите бургер']");
    private final By bunTab = By.xpath(".//span[text()='Булки']/..");
    private final By sauceTab = By.xpath(".//span[text()='Соусы']/..");
    private final By fillingTab = By.xpath(".//span[text()='Начинки']/..");
    private final By bunSection = By.xpath(".//h2[text()='Булки']");
    private final By sauceSection = By.xpath(".//h2[text()='Соусы']");
    private final By fillingSection = By.xpath(".//h2[text()='Начинки']");

    public MainPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get("https://stellarburgers.education-services.ru/");
        closeModalIfPresent();
    }

    @Step("Клик по кнопке «Войти в аккаунт»")
    public void clickLoginButton() {
        closeModalIfPresent();
        driver.findElement(loginButton).click();
    }

    @Step("Клик по кнопке «Личный Кабинет» (в хедере)")
    public void clickPersonalAccount() {
        header.clickPersonalAccount();
    }

    @Step("Клик по разделу «Булки»")
    public void clickBunTab() {
        closeModalIfPresent();
        driver.findElement(bunTab).click();
    }

    @Step("Клик по разделу «Соусы»")
    public void clickSauceTab() {
        closeModalIfPresent();
        driver.findElement(sauceTab).click();
    }

    @Step("Клик по разделу «Начинки»")
    public void clickFillingTab() {
        closeModalIfPresent();
        driver.findElement(fillingTab).click();
    }

    @Step("Проверить отображение раздела «Булки»")
    public boolean isBunSectionDisplayed() {
        return driver.findElement(bunSection).isDisplayed();
    }

    @Step("Проверить отображение раздела «Соусы»")
    public boolean isSauceSectionDisplayed() {
        return driver.findElement(sauceSection).isDisplayed();
    }

    @Step("Проверить отображение раздела «Начинки»")
    public boolean isFillingSectionDisplayed() {
        return driver.findElement(fillingSection).isDisplayed();
    }

    @Step("Проверить, что пользователь авторизован (отображается кнопка «Оформить заказ»)")
    public boolean isUserAuthorized() {
        return driver.findElement(By.xpath(".//button[text()='Оформить заказ']")).isDisplayed();
    }

    @Step("Проверить отображение заголовка конструктора")
    public boolean isConstructorHeaderDisplayed() {
        return driver.findElement(constructorHeader).isDisplayed();
    }

    public Header getHeader() {
        return header;
    }
}