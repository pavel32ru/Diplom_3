package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class RegisterPage extends BasePage {
    private final Header header;

    private final By nameField = By.xpath(".//label[text()='Имя']/following-sibling::input");
    private final By emailField = By.xpath(".//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    private final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath(".//a[text()='Войти']");
    private final By errorMessage = By.xpath(".//p[contains(@class, 'input__error')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    @Step("Открыть страницу регистрации")
    public void open() {
        driver.get("https://stellarburgers.education-services.ru/register");
        closeModalIfPresent();
    }

    @Step("Ввести имя: {name}")
    public void setName(String name) {
        closeModalIfPresent();
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        closeModalIfPresent();
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль: {password}")
    public void setPassword(String password) {
        closeModalIfPresent();
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Клик по кнопке «Зарегистрироваться»")
    public void clickRegisterButton() {
        closeModalIfPresent();
        driver.findElement(registerButton).click();
    }

    @Step("Регистрация нового пользователя (UI)")
    public void register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
    }

    @Step("Клик по ссылке «Войти»")
    public void clickLoginLink() {
        closeModalIfPresent();
        driver.findElement(loginLink).click();
    }

    @Step("Получить текст ошибки под полем пароля")
    public String getErrorMessageText() {
        return driver.findElement(errorMessage).getText();
    }

    public Header getHeader() {
        return header;
    }
}