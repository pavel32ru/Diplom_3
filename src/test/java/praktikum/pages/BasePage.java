package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Закрывает модальное окно, если оно присутствует.
     * Сначала ищет кнопку закрытия, если нет – нажимает Escape.
     */
    protected void closeModalIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.className("Modal_modal_overlay__x2ZCr")));
            try {
                driver.findElement(By.className("Modal_modal__close__TnKQ")).click();
            } catch (NoSuchElementException e) {
                driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
            }
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("Modal_modal_overlay__x2ZCr")));
        } catch (Exception e) {
            // окна нет – ничего не делаем
        }
    }
}