=package client;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class PetApiClient {

    private final String baseUrl;

    public PetApiClient() {
        // Base URL should be configurable via system property or environment variable
        this.baseUrl = System.getProperty("api.base.url", "TODO_base_url");
    }

    public Response getPetById(String petId) {
        // Endpoint URL is unknown, so using placeholder path with petId
        // User must replace TODO_base_url and endpoint path accordingly
        return RestAssured
                .given()
                .baseUri(baseUrl)
                .basePath("/TODO_endpoint_path/" + petId)
                .when()
                .get();
    }
}