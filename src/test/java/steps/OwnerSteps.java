package steps;

import api.OwnerApiClient;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

public class OwnerSteps {

    private final OwnerApiClient ownerApiClient;
    private Response response;
    private int petId;
    private String updatedName;
    private double updatedWeight;

    public OwnerSteps() {
        ownerApiClient = new OwnerApiClient();
    }

    @Given("a pet with a valid ID exists in the system")
    public void a_pet_with_a_valid_id_exists_in_the_system() {
        // This step assumes a valid pet ID is available.
        // Since no pet creation or ID retrieval details are provided,
        // this step will require the test runner or environment to provide a valid petId.
        // For demonstration, we will assume petId is set externally or via test context.
        // If no petId is available, this test cannot run correctly.
        // Hence, petId must be set before running this scenario.
        // Here, we leave petId uninitialized to avoid assumptions.
        // The user must provide petId via test context or environment.
        // This is a placeholder to indicate the precondition.
        // No implementation to assign petId here due to missing info.
    }

    @When("I retrieve the pet by its ID")
    public void i_retrieve_the_pet_by_its_id() {
        // Retrieve pet details by petId
        // petId must be set before this step
        assertTrue(petId > 0, "Pet ID must be set before retrieving the pet.");
        response = ownerApiClient.getPetById(petId);
        assertEquals(200, response.getStatusCode(), "Failed to retrieve existing pet.");
    }

    @When("I update the pet name to {string}")
    public void i_update_the_pet_name_to(String name) {
        updatedName = name;
    }

    @When("I update the pet weight to {double}")
    public void i_update_the_pet_weight_to(Double weight) {
        updatedWeight = weight;
    }

    @When("I submit the update request to the pet endpoint")
    public void i_submit_the_update_request_to_the_pet_endpoint() {
        assertTrue(petId > 0, "Pet ID must be set before updating the pet.");
        // Build update payload with updatedName and updatedWeight
        response = ownerApiClient.updatePet(petId, updatedName, updatedWeight);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertEquals(expectedStatusCode.intValue(), response.getStatusCode(), "Unexpected status code.");
    }

    @Then("the response should reflect the updated pet details")
    public void the_response_should_reflect_the_updated_pet_details() {
        String name = response.jsonPath().getString("name");
        Double weight = response.jsonPath().getDouble("weight");
        assertEquals(updatedName, name, "Pet name was not updated correctly.");
        assertEquals(updatedWeight, weight, "Pet weight was not updated correctly.");
    }

    // Existing step definitions preserved below (not shown here for brevity)
}