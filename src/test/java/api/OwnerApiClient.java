=package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class OwnerApiClient {

    private static final String BASE_PATH = "/api/owners";

    public Response getPetsByOwnerId(int ownerId) {
        return RestAssured
                .given()
                .basePath(BASE_PATH + "/" + ownerId + "/pets")
                .when()
                .get()
                .andReturn();
    }

    // Existing methods preserved
}