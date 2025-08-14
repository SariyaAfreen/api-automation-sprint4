package tests;

import org.junit.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import utils.ApiUtils;

public class AuthTests {

    @Test
    public void testAuthApi() {
        // Step 1 & 2 - Get token
        String access_token = ApiUtils.getAuthToken();
        System.out.println("Generated Token: " + access_token);

        // Step 3 - Call protected endpoint
        RestAssured.baseURI = "https://webapps.tekstac.com/MovieAPI/CinemaHallService";

        given()
            .header("Authorization", "Bearer " + access_token)
            .header("Accept", "application/json")
        .when()
            .get("/viewCinemaHallList")
        .then()
            .statusCode(200);
    }
}
