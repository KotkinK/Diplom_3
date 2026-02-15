package client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import dto.UserDTO;
import dto.UserResponseDTO;
import static io.restassured.RestAssured.given;

public class UserApiClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private String accessToken;

    public UserApiClient() {
        RestAssured.baseURI = BASE_URL;
    }

    public Response createUser(UserDTO user) {
        return given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post("/api/auth/register");
    }
    public Response loginUser(UserDTO user) {
        Response response = given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post("/api/auth/login");

        if (response.statusCode() == 200) {
            UserResponseDTO userResponse = response.as(UserResponseDTO.class);
            this.accessToken = userResponse.getAccessToken();
        }

        return response;
    }

    public Response deleteUser() {
        if (accessToken == null || accessToken.isEmpty()) {
            return null;
        }

        return given()
                .header("Authorization", accessToken)
                .when()
                .delete("/api/auth/user");
    }

    public Response deleteUser(String token) {
        return given()
                .header("Authorization", token)
                .when()
                .delete("/api/auth/user");
    }

    public String extractToken(Response response) {
        if (response.statusCode() == 200) {
            return response.jsonPath().getString("accessToken");
        }
        return null;
    }
}