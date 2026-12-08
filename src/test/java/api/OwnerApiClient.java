=package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PetApiClient {

    private String baseUri = System.getProperty("baseUri", "http://localhost:8080");
    private String petName;
    private Double petWeight;

    public Response getPetById(int petId) {
        return RestAssured.given()
                .baseUri(baseUri)
                .when()
                .get("/api/pets/" + petId)
                .then()
                .extract()
                .response();
    }

    public void setPetName(String name) {
        this.petName = name;
    }

    public void setPetWeight(Double weight) {
        this.petWeight = weight;
    }

    public Response updatePet(int petId) {
        RequestSpecification request = RestAssured.given()
                .baseUri(baseUri)
                .header("Content-Type", "application/json");

        String payload = buildPayload();

        return request
                .body(payload)
                .when()
                .put("/api/pets/" + petId)
                .then()
                .extract()
                .response();
    }

    private String buildPayload() {
        StringBuilder json = new StringBuilder("{");
        if (petName != null) {
            json.append("\"name\":\"").append(petName).append("\"");
        }
        if (petWeight != null) {
            if (petName != null) {
                json.append(",");
            }
            json.append("\"weight\":").append(petWeight);
        }
        json.append("}");
        return json.toString();
    }
}