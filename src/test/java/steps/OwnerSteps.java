package steps;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Map;

public class OwnerSteps {

    private Response response;
    private int ownerId;

    @Given("an existing owner with ID {int}")
    public void an_existing_owner_with_id(Integer id) {
        // Use the provided owner ID directly as per user requirement.
        this.ownerId = id;
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        // Replace {ownerId} placeholder if present in endpoint
        String resolvedEndpoint = endpoint.replace("{ownerId}", String.valueOf(ownerId));

        response = given()
                .when()
                .get(resolvedEndpoint)
                .then()
                .extract()
                .response();
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        Assertions.assertEquals(expectedStatusCode.intValue(), response.getStatusCode(),
                "Unexpected HTTP status code");
    }

    @Then("the response should contain only pets belonging to owner ID {int}")
    public void the_response_should_contain_only_pets_belonging_to_owner_id(Integer expectedOwnerId) {
        List<Map<String, Object>> pets = response.jsonPath().getList("$");

        Assertions.assertFalse(pets.isEmpty(), "The pets list should not be empty");

        for (Map<String, Object> pet : pets) {
            Map<String, Object> owner = (Map<String, Object>) pet.get("owner");
            Assertions.assertNotNull(owner, "Each pet should have an owner object");
            Integer actualOwnerId = (Integer) owner.get("id");
            Assertions.assertEquals(expectedOwnerId, actualOwnerId,
                    "Pet owner ID does not match expected owner ID");
        }
    }

    @Then("each pet should have a valid ID, name, birth date, and pet type")
    public void each_pet_should_have_a_valid_id_name_birth_date_and_pet_type() {
        List<Map<String, Object>> pets = response.jsonPath().getList("$");

        for (Map<String, Object> pet : pets) {
            Assertions.assertNotNull(pet.get("id"), "Pet ID should not be null");
            Assertions.assertTrue(pet.get("id") instanceof Integer, "Pet ID should be an integer");

            Assertions.assertNotNull(pet.get("name"), "Pet name should not be null");
            Assertions.assertTrue(pet.get("name") instanceof String, "Pet name should be a string");
            Assertions.assertFalse(((String) pet.get("name")).isEmpty(), "Pet name should not be empty");

            Assertions.assertNotNull(pet.get("birthDate"), "Pet birth date should not be null");
            Assertions.assertTrue(pet.get("birthDate") instanceof String, "Pet birth date should be a string");
            Assertions.assertFalse(((String) pet.get("birthDate")).isEmpty(), "Pet birth date should not be empty");

            Map<String, Object> petType = (Map<String, Object>) pet.get("type");
            Assertions.assertNotNull(petType, "Pet type should not be null");
            Assertions.assertNotNull(petType.get("id"), "Pet type ID should not be null");
            Assertions.assertNotNull(petType.get("name"), "Pet type name should not be null");
        }
    }
}