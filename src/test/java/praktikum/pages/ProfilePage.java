package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class ProfilePage extends BasePage {
    private final Header header;

    private final By logoutButton = By.xpath(".//button[text()='Выход']");
    private final By profileInfo = By.xpath(".//p[text()='В этом разделе вы можете изменить свои персональные данные']");

    public ProfilePage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    @Step("Клик по кнопке «Выход»")
    public void clickLogoutButton() {
        closeModalIfPresent();
        driver.findElement(logoutButton).click();
    }

    @Step("Проверить, что отображается информация профиля")
    public boolean isProfileInfoDisplayed() {
        return driver.findElement(profileInfo).isDisplayed();
    }

    public Header getHeader() {
        return header;
    }
}