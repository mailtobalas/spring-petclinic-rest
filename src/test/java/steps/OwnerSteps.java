=package steps;

import api.OwnerApiClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Map;

public class OwnerSteps {

    private final OwnerApiClient ownerApiClient = new OwnerApiClient();
    private Response response;
    private int ownerId;

    @Given("an existing owner with ID {int}")
    public void an_existing_owner_with_id(Integer id) {
        this.ownerId = id;
        // Precondition assumes owner exists; no creation here.
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        // Replace {ownerId} placeholder if present
        String resolvedEndpoint = endpoint.replace("{ownerId}", String.valueOf(ownerId));
        response = ownerApiClient.getOwnerPets(resolvedEndpoint);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        Assertions.assertEquals(expectedStatusCode.intValue(), response.getStatusCode(),
                "Unexpected status code");
    }

    @Then("the response should contain pets belonging only to owner with ID {int}")
    public void the_response_should_contain_pets_belonging_only_to_owner_with_id(Integer expectedOwnerId) {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        Assertions.assertFalse(pets.isEmpty(), "Pets list should not be empty");

        for (Map<String, Object> pet : pets) {
            Map<String, Object> owner = (Map<String, Object>) pet.get("owner");
            Assertions.assertNotNull(owner, "Pet owner should not be null");
            Integer actualOwnerId = (Integer) owner.get("id");
            Assertions.assertEquals(expectedOwnerId, actualOwnerId, "Pet owner ID mismatch");
        }
    }

    @Then("each pet should have a valid ID, name, birth date, and pet type")
    public void each_pet_should_have_valid_fields() {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        for (Map<String, Object> pet : pets) {
            Assertions.assertTrue(pet.containsKey("id") && pet.get("id") instanceof Integer,
                    "Pet ID is missing or invalid");
            Assertions.assertTrue(pet.containsKey("name") && pet.get("name") instanceof String && !((String) pet.get("name")).isEmpty(),
                    "Pet name is missing or empty");
            Assertions.assertTrue(pet.containsKey("birthDate") && pet.get("birthDate") instanceof String && !((String) pet.get("birthDate")).isEmpty(),
                    "Pet birth date is missing or empty");
            Assertions.assertTrue(pet.containsKey("type") && pet.get("type") instanceof Map,
                    "Pet type is missing or invalid");

            Map<String, Object> type = (Map<String, Object>) pet.get("type");
            Assertions.assertTrue(type.containsKey("name") && type.get("name") instanceof String && !((String) type.get("name")).isEmpty(),
                    "Pet type name is missing or empty");
        }
    }
}