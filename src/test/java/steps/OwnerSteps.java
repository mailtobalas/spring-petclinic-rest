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

    // Existing step definitions preserved

    @Given("an existing owner with ID {int}")
    public void an_existing_owner_with_id(Integer id) {
        this.ownerId = id;
        // No API call here; precondition assumed
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        // Assuming endpoint contains {ownerId} replaced by actual ownerId
        String resolvedEndpoint = endpoint.replace("{ownerId}", String.valueOf(ownerId));
        response = ownerApiClient.getPetsByOwnerId(ownerId);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertEquals(expectedStatusCode.intValue(), response.getStatusCode(), "Unexpected status code");
    }

    @Then("the response should contain pets belonging only to owner ID {int}")
    public void the_response_should_contain_pets_belonging_only_to_owner_id(Integer expectedOwnerId) {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        assertNotNull(pets, "Pets list is null");
        assertFalse(pets.isEmpty(), "Pets list is empty");

        for (Map<String, Object> pet : pets) {
            Integer petOwnerId = (Integer) pet.get("ownerId");
            assertEquals(expectedOwnerId, petOwnerId, "Pet ownerId does not match expected ownerId");
        }
    }

    @Then("each pet should have a valid ID, name, birth date, and pet type")
    public void each_pet_should_have_valid_fields() {
        List<Map<String, Object>> pets = response.jsonPath().getList("");

        for (Map<String, Object> pet : pets) {
            assertNotNull(pet.get("id"), "Pet ID is null");
            assertTrue(pet.get("id") instanceof Integer, "Pet ID is not an Integer");

            assertNotNull(pet.get("name"), "Pet name is null");
            assertTrue(pet.get("name") instanceof String && !((String) pet.get("name")).isEmpty(), "Pet name is invalid");

            assertNotNull(pet.get("birthDate"), "Pet birthDate is null");
            assertTrue(pet.get("birthDate") instanceof String && !((String) pet.get("birthDate")).isEmpty(), "Pet birthDate is invalid");

            assertNotNull(pet.get("type"), "Pet type is null");
            assertTrue(pet.get("type") instanceof Map, "Pet type is not an object");

            Map<String, Object> type = (Map<String, Object>) pet.get("type");
            assertNotNull(type.get("name"), "Pet type name is null");
            assertTrue(type.get("name") instanceof String && !((String) type.get("name")).isEmpty(), "Pet type name is invalid");
        }
    }
}