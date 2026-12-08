package steps;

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
        // No API call here; assume owner exists as per precondition
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        // Replace {ownerId} placeholder with actual ownerId if present
        String resolvedEndpoint = endpoint.replace("{ownerId}", String.valueOf(ownerId));
        response = ownerApiClient.getOwnerPets(ownerId);
    }

    @Then("the API response status code should be {int}")
    public void the_api_response_status_code_should_be(Integer expectedStatusCode) {
        Assertions.assertEquals(expectedStatusCode.intValue(), response.getStatusCode(),
                "Unexpected status code");
    }

    @Then("the response should contain only pets registered to owner with ID {int}")
    public void the_response_should_contain_only_pets_registered_to_owner_with_id(Integer expectedOwnerId) {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        Assertions.assertNotNull(pets, "Pets list is null");
        for (Map<String, Object> pet : pets) {
            Integer petOwnerId = response.jsonPath().getInt("find { it.id == " + pet.get("id") + " }.ownerId");
            Assertions.assertEquals(expectedOwnerId.intValue(), petOwnerId,
                    "Pet belongs to a different owner");
        }
    }

    @Then("each pet in the response should have a valid ID, name, birth date, and pet type")
    public void each_pet_in_the_response_should_have_valid_fields() {
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        Assertions.assertNotNull(pets, "Pets list is null");
        for (Map<String, Object> pet : pets) {
            Assertions.assertTrue(pet.containsKey("id") && pet.get("id") != null, "Pet ID is missing or null");
            Assertions.assertTrue(pet.containsKey("name") && pet.get("name") != null, "Pet name is missing or null");
            Assertions.assertTrue(pet.containsKey("birthDate") && pet.get("birthDate") != null, "Pet birth date is missing or null");
            Assertions.assertTrue(pet.containsKey("type") && pet.get("type") != null, "Pet type is missing or null");
        }
    }
}