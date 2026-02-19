package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class Header extends BasePage {
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    private final By logo = By.className("AppHeader_header__logo__2D0X2");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");

    public Header(WebDriver driver) {
        super(driver);
    }

    @Step("Клик по кнопке «Конструктор»")
    public void clickConstructorButton() {
        closeModalIfPresent();
        driver.findElement(constructorButton).click();
    }

    @Step("Клик по логотипу Stellar Burgers")
    public void clickLogo() {
        closeModalIfPresent();
        driver.findElement(logo).click();
    }

    @Step("Клик по кнопке «Личный Кабинет»")
    public void clickPersonalAccount() {
        closeModalIfPresent();
        driver.findElement(personalAccountButton).click();
    }
}