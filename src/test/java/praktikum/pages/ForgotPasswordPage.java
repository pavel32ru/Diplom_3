package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class ForgotPasswordPage extends BasePage {
    private final Header header;

    private final By loginLink = By.xpath(".//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    @Step("Открыть страницу восстановления пароля")
    public void open() {
        driver.get("https://stellarburgers.education-services.ru/forgot-password");
        closeModalIfPresent();
    }

    @Step("Клик по ссылке «Войти»")
    public void clickLoginLink() {
        closeModalIfPresent();
        driver.findElement(loginLink).click();
    }

    public Header getHeader() {
        return header;
    }
}