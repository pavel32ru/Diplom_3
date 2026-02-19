package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.models.User;

import static org.junit.Assert.assertTrue;

public class LogoutTest extends BaseTest {

    private User user;
    private String token;

    @Before
    public void createAndLoginUser() {
        user = apiSteps.createUniqueUser();
        token = apiSteps.getToken(apiSteps.registerUser(user));

        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.login(user.getEmail(), user.getPassword());
    }

    @Test
    @DisplayName("Выход из аккаунта по кнопке «Выйти» в личном кабинете")
    public void testLogout() {
        mainPage.clickPersonalAccount();
        profilePage.clickLogoutButton();
        assertTrue("Пользователь не разлогинился", loginPage.isLoginButtonDisplayed()); // добавить метод
    }
}