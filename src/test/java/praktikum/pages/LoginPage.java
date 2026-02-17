package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class LoginPage extends BasePage {
    private final Header header;

    private final By emailField = By.xpath(".//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath(".//button[text()='Войти']");
    private final By registerLink = By.xpath(".//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath(".//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        closeModalIfPresent();
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        closeModalIfPresent();
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Клик по кнопке «Войти»")
    public void clickLoginButton() {
        closeModalIfPresent();
        driver.findElement(loginButton).click();
    }

    @Step("Выполнить вход с email: {email}, пароль: {password}")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    @Step("Клик по ссылке «Зарегистрироваться»")
    public void clickRegisterLink() {
        closeModalIfPresent();
        driver.findElement(registerLink).click();
    }

    @Step("Клик по ссылке «Восстановить пароль»")
    public void clickForgotPasswordLink() {
        closeModalIfPresent();
        driver.findElement(forgotPasswordLink).click();
    }

    @Step("Проверить отображение формы логина")
    public boolean isDisplayed() {
        return driver.findElement(loginButton).isDisplayed();
    }

    @Step("Проверить отображение кнопки «Войти»")
    public boolean isLoginButtonDisplayed() {
        return driver.findElement(loginButton).isDisplayed();
    }

    public Header getHeader() {
        return header;
    }
}