package clients;

import dto.userDto.User;
import dto.userDto.UserResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UserApi {
    private static final String USER_ENDPOINT = "/user";

    // Метод для создания пользователя. Принимает наш DTO-объект и возвращает сырой Response
    public Response loginUser(String username, String password) {
        return given()
                .queryParam("username", username)
                .queryParam("password", password)
                .when()
                .get(USER_ENDPOINT + "/login");
    }

    public UserResponse createUser(User user, String sessionId) {
        return given()
                .contentType(ContentType.JSON)
                .header("api_key", sessionId)
                .body(user)
                .when()
                .post(USER_ENDPOINT)
                .then()
                .statusCode(200)
                .extract().as(UserResponse.class);
    }
}
