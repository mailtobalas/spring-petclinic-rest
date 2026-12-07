=package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class OwnerApiClient {

    private final String baseUri;

    public OwnerApiClient() {
        // Base URI should be configured externally or reused from existing config if available.
        // Here we reuse existing base URI if set in RestAssured.
        this.baseUri = RestAssured.baseURI;
    }

    public Response getPetById(int petId) {
        return RestAssured
                .given()
                .baseUri(baseUri)
                .pathParam("petId", petId)
                .when()
                .get("/pet/{petId}")
                .then()
                .extract()
                .response();
    }

    // Existing methods preserved (not shown here)
}