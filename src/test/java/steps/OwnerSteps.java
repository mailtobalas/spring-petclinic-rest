// Existing imports and package declaration preserved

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

    // Existing step definitions preserved

    @Given("an existing owner with ID {int}")
    public void an_existing_owner_with_id(Integer id) {
        this.ownerId = id;
        // No API call here; precondition assumed
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        // Replace {ownerId} placeholder if present
        String resolvedEndpoint = endpoint.replace("{ownerId}", ownerId.toString());
        response = ownerApiClient.getPetsByOwnerId(ownerId);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertEquals(expectedStatusCode.intValue(), response.getStatusCode(), "Unexpected status code");
    }

    @Then("the response should contain only pets belonging to owner ID {int}")
    public void the_response_should_contain_only_pets_belonging_to_owner_id(Integer expectedOwnerId) {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        assertNotNull(pets, "Pets list should not be null");
        for (Map<String, Object> pet : pets) {
            Integer petOwnerId = ((Number) pet.get("ownerId")).intValue();
            assertEquals(expectedOwnerId.intValue(), petOwnerId, "Pet ownerId does not match expected ownerId");
        }
    }

    @Then("each pet in the response should have a valid ID, name, birth date, and pet type")
    public void each_pet_in_the_response_should_have_valid_fields() {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        assertNotNull(pets, "Pets list should not be null");
        for (Map<String, Object> pet : pets) {
            assertNotNull(pet.get("id"), "Pet ID should not be null");
            assertTrue(pet.get("id") instanceof Integer, "Pet ID should be an integer");

            assertNotNull(pet.get("name"), "Pet name should not be null");
            assertTrue(pet.get("name") instanceof String, "Pet name should be a string");

            assertNotNull(pet.get("birthDate"), "Pet birthDate should not be null");
            assertTrue(pet.get("birthDate") instanceof String, "Pet birthDate should be a string");

            assertNotNull(pet.get("type"), "Pet type should not be null");
            assertTrue(pet.get("type") instanceof Map, "Pet type should be an object");
            Map<String, Object> type = (Map<String, Object>) pet.get("type");
            assertNotNull(type.get("id"), "Pet type id should not be null");
            assertNotNull(type.get("name"), "Pet type name should not be null");
        }
    }
}