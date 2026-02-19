package praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.models.Credentials;
import praktikum.models.User;

import static org.junit.Assert.assertTrue;

public class NavigationTest extends BaseTest {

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

    @After
    public void deleteUser() {
        if (token != null) {
            apiSteps.deleteUser(token);
        }
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику на «Личный Кабинет»")
    public void testGoToPersonalAccount() {
        mainPage.clickPersonalAccount();
        assertTrue("Страница профиля не открылась", profilePage.isProfileInfoDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на «Конструктор»")
    public void testGoToConstructorFromProfile() {
        mainPage.clickPersonalAccount();
        profilePage.getHeader().clickConstructorButton();
        assertTrue("Конструктор не открылся", mainPage.isConstructorHeaderDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    public void testGoToConstructorByLogoFromProfile() {
        mainPage.clickPersonalAccount();
        profilePage.getHeader().clickLogo();
        assertTrue("Конструктор не открылся", mainPage.isConstructorHeaderDisplayed());
    }
}