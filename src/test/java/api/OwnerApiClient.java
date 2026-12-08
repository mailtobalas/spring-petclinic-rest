package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class OwnerApiClient {

    private static final String BASE_PATH = "/api/owners";

    public Response getOwnerPets(String endpoint) {
        return RestAssured
                .given()
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    // Existing methods preserved below
}
