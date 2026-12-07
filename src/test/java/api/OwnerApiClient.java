=package client;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class PetApiClient {

    private final String baseUrl;

    public PetApiClient() {
        // Base URL should be configurable; placeholder here
        this.baseUrl = System.getProperty("api.base.url", "http://localhost:8080/api");
    }

    public Response getPetById(String petId) {
        return RestAssured
                .given()
                .baseUri(baseUrl)
                .basePath("/pet/{petId}")
                .pathParam("petId", petId)
                .when()
                .get()
                .andReturn();
    }

    // Existing methods preserved
}