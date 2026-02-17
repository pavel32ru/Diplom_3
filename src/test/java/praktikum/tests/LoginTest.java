package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.pages.*;
import praktikum.models.User;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    private User user;
    private String token;

    @Before
    public void createUserViaApi() {
        user = apiSteps.createUniqueUser();
        token = apiSteps.getToken(apiSteps.registerUser(user));
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    public void testLoginViaMainPageButton() {
        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Пользователь не авторизован", mainPage.isUserAuthorized()); // добавить метод
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    public void testLoginViaPersonalAccount() {
        mainPage.open();
        mainPage.clickPersonalAccount();
        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Пользователь не авторизован", mainPage.isUserAuthorized());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void testLoginViaRegisterForm() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Пользователь не авторизован", mainPage.isUserAuthorized());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        ForgotPasswordPage forgotPage = new ForgotPasswordPage(driver);
        forgotPage.open(); // нужно реализовать
        forgotPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Пользователь не авторизован", mainPage.isUserAuthorized());
    }
}