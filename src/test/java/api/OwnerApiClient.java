=package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class OwnerApiClient {

    private final String baseUri;

    public OwnerApiClient() {
        // Assuming base URI is configured in RestAssured.baseURI or elsewhere in the project
        this.baseUri = RestAssured.baseURI;
    }

    /**
     * Sends a GET request to retrieve all pets for a specific owner.
     * @param endpoint The endpoint path, e.g. "/api/owners/1/pets"
     * @return Response object from the API call
     */
    public Response getOwnerPets(String endpoint) {
        return RestAssured
                .given()
                .baseUri(baseUri)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }
}