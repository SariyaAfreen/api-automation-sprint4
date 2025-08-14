package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiUtils {

    public static String getAuthToken() {
        RestAssured.baseURI = "https://webapps.tekstac.com/OAuthRestApi/webapi";

        // Step 1: Login to get auth_code
        Response loginResponse = given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("username", "user1")   // update if different
                .formParam("password", "pass123") // update if different
                .post("/auth/login");

        System.out.println("Login Response: " + loginResponse.asPrettyString());
        loginResponse.then().statusCode(200);

        String authCode = loginResponse.jsonPath().getString("auth_code");
        if (authCode == null || authCode.isEmpty()) {
            throw new RuntimeException("No auth_code returned! Check credentials or API response.");
        }

        // Step 2: Exchange auth_code for access_token
        Response tokenResponse = given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("auth_code", authCode)
                .post("/auth/token");

        System.out.println("Token Response: " + tokenResponse.asPrettyString());
        tokenResponse.then().statusCode(200);

        String accessToken = tokenResponse.jsonPath().getString("access_token");
        if (accessToken == null || accessToken.isEmpty()) {
            throw new RuntimeException("No access_token returned! Check credentials or API response.");
        }

        return accessToken;
    }
}
