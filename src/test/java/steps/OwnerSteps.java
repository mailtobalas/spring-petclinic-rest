=package steps;

import api.OwnerApiClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OwnerSteps {

    private final OwnerApiClient ownerApiClient = new OwnerApiClient();
    private Response response;
    private Integer existingPetId;

    @Given("a pet with a valid ID exists in the system")
    public void a_pet_with_a_valid_id_exists_in_the_system() {
        // This step assumes a pet exists; the actual pet ID must be set externally or retrieved.
        // Since no pet creation or retrieval step is provided, this is a placeholder.
        // The existingPetId must be set before update.
        // For demonstration, we leave existingPetId null to indicate missing info.
        existingPetId = null; // Missing pet ID - cannot invent
    }

    @When("I update the pet's details with name {string} and weight {double}")
    public void i_update_the_pet_s_details_with_name_and_weight(String name, Double weight) {
        if (existingPetId == null) {
            throw new IllegalStateException("Pet ID is not set. Cannot perform update without a valid pet ID.");
        }
        response = ownerApiClient.updatePet(existingPetId, name, weight);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertEquals(expectedStatusCode.intValue(), response.getStatusCode());
    }
}