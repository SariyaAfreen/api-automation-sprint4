package tests;

import org.junit.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItem;
import utils.ApiUtils;
import io.restassured.response.Response;

public class AddCinemaHallTests {

    @Test
    public void testAddCinemaHall() {
        String access_token = ApiUtils.getAuthToken();
        System.out.println("Generated Token: " + access_token);

        String baseURI = "https://webapps.tekstac.com/MovieAPI/CinemaHallService";

        Response response = given()
            .baseUri(baseURI)
            .header("Authorization", "Bearer " + access_token)
            .header("Accept", "application/json")
            .contentType("application/x-www-form-urlencoded")
            .formParam("cinemaHallName", "PVR City Center")
            .formParam("screenName", "Screen5")
            .formParam("movieName", "Inception")
            .formParam("startTime", "6.00 pm")
            .formParam("endTime", "9.00 pm")
            .formParam("totalSeats", 200)
            .formParam("seatStatus", "AVAILABLE")
            .formParam("ticketPrice", 250.0)
            .formParam("city", "Hyderabad")
        .when()
            .post("/addCinemaHall");

        // Print full response for debugging
        System.out.println("Response: " + response.asPrettyString());

        // Assertion: verify our hall name exists in the list
        response.then()
            .statusCode(200)
            .body("cinemaHallName", hasItem("PVR City Center"));

        // If assertion passes, print success message
        System.out.println("Cinema Hall added successfully ✅");
    }
}
