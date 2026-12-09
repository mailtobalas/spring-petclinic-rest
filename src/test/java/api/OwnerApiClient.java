package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class OwnerApiClient {

    private final String baseUri = System.getProperty("api.base.uri", "http://localhost:8080");

    // Existing methods preserved above this point

    /**
     * Updates an existing pet's details.
     *
     * @param petId The ID of the pet to update.
     * @param name The new name of the pet.
     * @param weight The new weight of the pet.
     * @return The Response from the API.
     */
    public Response updatePet(int petId, String name, double weight) {
        RequestSpecification request = RestAssured.given()
                .baseUri(baseUri)
                .basePath("/api/pets/{petId}")
                .pathParam("petId", petId)
                .header("Content-Type", "application/json")
                .body("{\"name\":\"" + name + "\", \"weight\":" + weight + "}");

        return request.put();
    }
}
