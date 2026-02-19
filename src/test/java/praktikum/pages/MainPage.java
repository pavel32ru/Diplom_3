package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;

import java.time.Duration;

public class MainPage extends BasePage {
    private final Header header;

    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By constructorHeader = By.xpath(".//h1[text()='Соберите бургер']");
    private final By bunTab = By.xpath(".//span[text()='Булки']/..");
    private final By sauceTab = By.xpath(".//span[text()='Соусы']/..");
    private final By fillingTab = By.xpath(".//span[text()='Начинки']/..");
    private final String activeTabClass = "tab_tab_type_current__2BEPc";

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

    @Step("Клик по разделу «Булки» и ожидание активации")
    public void clickBunTab() {
        closeModalIfPresent();
        driver.findElement(bunTab).click();
        waitForTabToBeActive(bunTab);
    }

    @Step("Клик по разделу «Соусы» и ожидание активации")
    public void clickSauceTab() {
        closeModalIfPresent();
        driver.findElement(sauceTab).click();
        waitForTabToBeActive(sauceTab);
    }

    @Step("Клик по разделу «Начинки» и ожидание активации")
    public void clickFillingTab() {
        closeModalIfPresent();
        driver.findElement(fillingTab).click();
        waitForTabToBeActive(fillingTab);
    }

    private void waitForTabToBeActive(By tabLocator) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.attributeContains(tabLocator, "class", activeTabClass));
    }

    @Step("Проверить, что активен раздел «Булки»")
    public boolean isBunTabActive() {
        return driver.findElement(bunTab).getAttribute("class").contains(activeTabClass);
    }

    @Step("Проверить, что активен раздел «Соусы»")
    public boolean isSauceTabActive() {
        return driver.findElement(sauceTab).getAttribute("class").contains(activeTabClass);
    }

    @Step("Проверить, что активен раздел «Начинки»")
    public boolean isFillingTabActive() {
        return driver.findElement(fillingTab).getAttribute("class").contains(activeTabClass);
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