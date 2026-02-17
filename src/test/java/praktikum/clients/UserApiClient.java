package praktikum.clients;

import io.restassured.response.Response;
import praktikum.models.User;
import praktikum.models.Credentials;

import static io.restassured.RestAssured.given;

public class UserApiClient extends BaseApiClient {

    private static final String REGISTER = "/api/auth/register";
    private static final String LOGIN = "/api/auth/login";
    private static final String USER = "/api/auth/user";

    public Response createUser(User user) {
        return given()
                .spec(getBaseSpec())
                .body(user)
                .when()
                .post(REGISTER);
    }

    public Response loginUser(Credentials creds) {
        return given()
                .spec(getBaseSpec())
                .body(creds)
                .when()
                .post(LOGIN);
    }

    public Response deleteUser(String token) {
        return given()
                .spec(getBaseSpec())
                .header("Authorization", token)
                .when()
                .delete(USER);
    }
}