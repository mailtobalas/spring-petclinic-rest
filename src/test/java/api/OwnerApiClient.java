=package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class OwnerApiClient {

    private final String baseUri = System.getProperty("baseUri", "http://localhost:9966/petclinic/api");

    private RequestSpecification given() {
        return RestAssured.given()
                .baseUri(baseUri)
                .contentType("application/json");
    }

    public Response updatePet(Integer petId, String name, Double weight) {
        if (petId == null) {
            throw new IllegalArgumentException("petId must not be null");
        }
        // Construct JSON payload for update
        String payload = String.format("{\"name\":\"%s\",\"weight\":%s}", name, weight);

        return given()
                .body(payload)
                .when()
                .put("/pets/{petId}", petId)
                .then()
                .extract()
                .response();
    }
}