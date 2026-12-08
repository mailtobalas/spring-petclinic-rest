package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class OwnerApiClient {

    private static final String BASE_PATH = "/api/owners";

    public Response getOwnerPets(int ownerId) {
        return RestAssured
                .given()
                .basePath(BASE_PATH + "/" + ownerId + "/pets")
                .when()
                .get()
                .then()
                .extract()
                .response();
    }

    // Existing methods preserved below (not shown here)
}
