package praktikum;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.clients.UserApiClient;
import praktikum.models.Credentials;
import praktikum.models.User;

import java.util.Locale;

public class ApiSteps {
    private final UserApiClient userApiClient = new UserApiClient();
    private final Faker faker = new Faker(new Locale("ru"));

    @Step("Создание уникального пользователя с помощью Faker")
    public User createUniqueUser() {
        String email = faker.internet().emailAddress();
        String password = faker.internet().password(6, 10);
        String name = faker.name().firstName();
        return new User(email, password, name);
    }

    @Step("Регистрация пользователя через API")
    public Response registerUser(User user) {
        return userApiClient.createUser(user);
    }

    @Step("Логин пользователя через API")
    public Response loginUser(Credentials creds) {
        return userApiClient.loginUser(creds);
    }

    @Step("Удаление пользователя через API")
    public void deleteUser(String token) {
        userApiClient.deleteUser(token);
    }

    @Step("Получение токена из ответа")
    public String getToken(Response response) {
        return response.path("accessToken");
    }
}