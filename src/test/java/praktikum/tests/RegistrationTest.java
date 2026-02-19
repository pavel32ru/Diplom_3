package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.models.Credentials;
import praktikum.models.User;
import praktikum.pages.LoginPage;
import praktikum.pages.RegisterPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    private String token;

    @After
    public void deleteUser() {
        if (token != null) {
            apiSteps.deleteUser(token);
        }
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    public void testSuccessfulRegistration() {
        User user = apiSteps.createUniqueUser();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        // Получаем токен через API для последующего удаления
        token = apiSteps.getToken(apiSteps.loginUser(new Credentials(user.getEmail(), user.getPassword())));

        LoginPage loginPage = new LoginPage(driver);
        assertTrue("Форма логина не отображается", loginPage.isDisplayed());
    }

    @Test
    @DisplayName("Ошибка при регистрации с паролем менее 6 символов")
    public void testRegistrationWithShortPassword() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register("TestName", "test@yandex.ru", "123");

        String errorText = registerPage.getErrorMessageText();
        assertEquals("Некорректное сообщение об ошибке",
                "Некорректный пароль", errorText);
    }
}