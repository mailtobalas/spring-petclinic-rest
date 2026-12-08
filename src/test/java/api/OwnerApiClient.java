=package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class OwnerApiClient {

    private final String baseUri = RestAssured.baseURI;

    // Existing methods preserved here...

    /**
     * Update an existing pet's details.
     *
     * @param petId  The ID of the pet to update.
     * @param name   The new name of the pet.
     * @param weight The new weight of the pet.
     * @return The Response object from the PUT request.
     */
    public Response updatePet(int petId, String name, Double weight) {
        RequestSpecification request = RestAssured.given()
                .baseUri(baseUri)
                .basePath("/api/pets/{petId}")
                .pathParam("petId", petId)
                .header("Content-Type", "application/json");

        // Construct JSON payload with provided fields
        String jsonBody = String.format("{\"name\":\"%s\",\"weight\":%s}", name, weight);

        return request.body(jsonBody)
                .put();
    }
}