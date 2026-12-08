package steps;

import api.OwnerApiClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

public class OwnerSteps {

    private final OwnerApiClient ownerApiClient = new OwnerApiClient();
    private Response response;
    private int ownerId;

    @Given("an existing owner with ID {int}")
    public void an_existing_owner_with_id(Integer id) {
        this.ownerId = id;
        // Precondition assumed: owner with this ID exists in the system.
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        // Replace {ownerId} placeholder with actual ownerId if present
        String resolvedEndpoint = endpoint.replace("{ownerId}", String.valueOf(ownerId));
        response = ownerApiClient.getOwnerPets(resolvedEndpoint);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertEquals(expectedStatusCode.intValue(), response.getStatusCode(),
                "Unexpected status code");
    }

    @Then("the response should contain pets belonging only to owner with ID {int}")
    public void the_response_should_contain_pets_belonging_only_to_owner_with_id(Integer expectedOwnerId) {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        assertNotNull(pets, "Pets list should not be null");
        assertFalse(pets.isEmpty(), "Pets list should not be empty");

        for (Map<String, Object> pet : pets) {
            Integer petOwnerId = (Integer) ((Map<String, Object>) pet.get("owner")).get("id");
            assertEquals(expectedOwnerId, petOwnerId, "Pet owner ID mismatch");
        }
    }

    @Then("each pet should have a valid ID, name, birth date, and pet type")
    public void each_pet_should_have_valid_fields() {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        for (Map<String, Object> pet : pets) {
            assertNotNull(pet.get("id"), "Pet ID should not be null");
            assertTrue(pet.get("id") instanceof Integer, "Pet ID should be an integer");

            assertNotNull(pet.get("name"), "Pet name should not be null");
            assertTrue(pet.get("name") instanceof String && !((String) pet.get("name")).isEmpty(),
                    "Pet name should be a non-empty string");

            assertNotNull(pet.get("birthDate"), "Pet birth date should not be null");
            assertTrue(pet.get("birthDate") instanceof String && !((String) pet.get("birthDate")).isEmpty(),
                    "Pet birth date should be a non-empty string");

            Map<String, Object> petType = (Map<String, Object>) pet.get("type");
            assertNotNull(petType, "Pet type should not be null");
            assertNotNull(petType.get("id"), "Pet type ID should not be null");
            assertNotNull(petType.get("name"), "Pet type name should not be null");
            assertTrue(petType.get("name") instanceof String && !((String) petType.get("name")).isEmpty(),
                    "Pet type name should be a non-empty string");
        }
    }
}