package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class OwnerApiClient {

    private final RequestSpecification requestSpec;

    public OwnerApiClient() {
        // Assume base URI and authentication are configured elsewhere or here
        requestSpec = RestAssured.given()
                .baseUri("http://localhost:9966/petclinic") // Base URI assumed from existing tests
                .header("Content-Type", "application/json");
    }

    // Existing methods preserved below (not shown here for brevity)

    public Response getPetById(int petId) {
        return requestSpec
                .when()
                .get("/api/pets/" + petId)
                .then()
                .extract()
                .response();
    }

    public Response updatePet(int petId, String name, double weight) {
        String payload = String.format("{\"name\":\"%s\",\"weight\":%s}", name, weight);
        return requestSpec
                .body(payload)
                .when()
                .put("/api/pets/" + petId)
                .then()
                .extract()
                .response();
    }

    // Existing methods preserved above (not shown here for brevity)
}
