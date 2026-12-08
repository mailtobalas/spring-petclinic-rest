=package steps;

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
        // No API call here; assume owner exists as per precondition.
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        // Use the OwnerApiClient to send the GET request for owner's pets.
        // The endpoint string is expected to be "/api/owners/{ownerId}/pets"
        response = ownerApiClient.getPetsByOwnerId(ownerId);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertEquals(expectedStatusCode.intValue(), response.getStatusCode(), "Unexpected status code");
    }

    @Then("the response should contain pets registered to owner with ID {int}")
    public void the_response_should_contain_pets_registered_to_owner_with_id(Integer expectedOwnerId) {
        List<Map<String, Object>> pets = response.jsonPath().getList("$");
        assertNotNull(pets, "Pets list is null");
        assertFalse(pets.isEmpty(), "Pets list is empty");

        for (Map<String, Object> pet : pets) {
            Integer petOwnerId = (Integer) ((Map<String, Object>) pet.get("owner")).get("id");
            assertEquals(expectedOwnerId, petOwnerId, "Pet belongs to a different owner");
        }
    }

    @Then("each pet should have a valid ID, name, birth date, and pet type")
    public void each_pet_should_have_valid_id_name_birth_date_and_pet_type() {
        List<Map<String, Object>> pets = response.jsonPath().getList("$");
        for (Map<String, Object> pet : pets) {
            assertNotNull(pet.get("id"), "Pet ID is null");
            assertNotNull(pet.get("name"), "Pet name is null");
            assertNotNull(pet.get("birthDate"), "Pet birth date is null");
            assertNotNull(pet.get("type"), "Pet type is null");
            // Additional type checks can be added if needed, but not invented here.
        }
    }

    @Then("no pets belonging to other owners should be included")
    public void no_pets_belonging_to_other_owners_should_be_included() {
        List<Map<String, Object>> pets = response.jsonPath().getList("$");
        for (Map<String, Object> pet : pets) {
            Integer petOwnerId = (Integer) ((Map<String, Object>) pet.get("owner")).get("id");
            assertEquals(ownerId, petOwnerId, "Found pet belonging to a different owner");
        }
    }
}