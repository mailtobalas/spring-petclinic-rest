=package steps;

import api.OwnerApiClient;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

public class OwnerSteps {

    private final OwnerApiClient ownerApiClient = new OwnerApiClient();
    private Response response;
    private int existingPetId;

    @Given("a pet with a valid ID exists in the system")
    public void a_pet_with_a_valid_id_exists_in_the_system() {
        // This step assumes a pet exists; since no pet creation or ID retrieval is specified,
        // the existingPetId must be set externally or retrieved from context.
        // Without explicit pet ID or creation steps, this is a placeholder.
        // For demonstration, this method does not assign a value to existingPetId.
        // The actual pet ID must be provided by test setup or external fixture.
        // This is a limitation due to missing pet ID details in requirements.
        // No API call is made here.
    }

    @When("I update the pet's name to {string}")
    public void i_update_the_pet_s_name_to(String name) {
        // Store the new name for update payload
        // Implementation detail: store in a local variable or map
        // Since no shared context class is specified, using instance variables
        // For simplicity, store in a map or variables
        // Here, we will prepare the update payload in the next step
        // This method sets the name in a local variable
        this.updatedName = name;
    }

    @When("I update the pet's weight to {double}")
    public void i_update_the_pet_s_weight_to(Double weight) {
        this.updatedWeight = weight;
    }

    @When("I submit the update request for the pet")
    public void i_submit_the_update_request_for_the_pet() {
        if (existingPetId == 0) {
            fail("Pet ID is not set. Cannot perform update without a valid pet ID.");
        }
        // Call the API client to update the pet
        response = ownerApiClient.updatePet(existingPetId, updatedName, updatedWeight);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertNotNull(response, "Response is null. Update request was not performed.");
        assertEquals(expectedStatusCode.intValue(), response.getStatusCode(),
                "Unexpected status code.");
    }

    // Private fields to hold update data
    private String updatedName;
    private Double updatedWeight;
}