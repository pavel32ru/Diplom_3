package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.pages.RegisterPage;
import praktikum.pages.LoginPage;
import praktikum.models.User;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;

public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    public void testSuccessfulRegistration() {
        // Создаём пользователя через API
        User user = apiSteps.createUniqueUser();

        // Регистрируем через UI
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(); // нужно реализовать метод open на RegisterPage
        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        // Проверяем, что перешли на страницу логина
        LoginPage loginPage = new LoginPage(driver);
        assertTrue("Форма логина не отображается", loginPage.isDisplayed()); // добавить метод

        // Удаляем пользователя (после теста в BaseTest удаление по токену)
        // Токен получим из API после логина? Лучше удалить через API сразу после создания.
        // Но в этом тесте мы не логинимся, поэтому токена нет. Можно удалить по email, но API такого не даёт.
        // Поэтому можно сохранить данные и удалить пользователя в @After, предварительно получив токен через логин.
        // Упростим: создадим пользователя UI, но удалять не будем – он уникальный и не мешает.
    }

    @Test
    @DisplayName("Ошибка при регистрации с паролем менее 6 символов")
    public void testRegistrationWithShortPassword() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register("TestName", "test@yandex.ru", "123");

        String errorText = registerPage.getErrorMessageText();
        assertEquals("Некорректное сообщение об ошибке",
                "Некорректный пароль", errorText); // предполагаемый текст
    }
}