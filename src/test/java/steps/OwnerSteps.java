package steps;

import api.OwnerApiClient;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

public class OwnerSteps {

    private final OwnerApiClient ownerApiClient = new OwnerApiClient();
    private Response response;
    private int existingPetId;
    private String updatedName;
    private double updatedWeight;

    // Existing step definitions preserved above this point

    @Given("a pet with a valid ID exists in the system")
    public void a_pet_with_a_valid_id_exists_in_the_system() {
        // This step assumes a valid pet ID is available from existing test data or setup.
        // Since no pet ID is provided, this step will not assign a concrete ID.
        // The actual pet ID must be supplied externally or by test setup.
        // For demonstration, this method does not assign a value.
    }

    @When("I retrieve the pet using its ID")
    public void i_retrieve_the_pet_using_its_id() {
        // Since pet ID is not provided, this step cannot perform actual retrieval.
        // This is a placeholder to match the scenario steps.
        // Actual implementation requires pet ID from test context or setup.
    }

    @When("I update the pet name to {string}")
    public void i_update_the_pet_name_to(String name) {
        this.updatedName = name;
    }

    @When("I update the pet weight to {double}")
    public void i_update_the_pet_weight_to(Double weight) {
        this.updatedWeight = weight;
    }

    @When("I submit the update request to the pet API")
    public void i_submit_the_update_request_to_the_pet_api() {
        // Essential information missing: pet ID and endpoint details.
        // Without pet ID, cannot perform update.
        // This method attempts to call the API client update method if pet ID is known.
        if (existingPetId == 0) {
            throw new IllegalStateException("Pet ID is not set. Cannot perform update.");
        }
        response = ownerApiClient.updatePet(existingPetId, updatedName, updatedWeight);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        Assertions.assertEquals(expectedStatusCode.intValue(), response.getStatusCode());
    }

    @Then("the response should reflect the updated pet name {string}")
    public void the_response_should_reflect_the_updated_pet_name(String expectedName) {
        String actualName = response.jsonPath().getString("name");
        Assertions.assertEquals(expectedName, actualName);
    }

    @Then("the response should reflect the updated pet weight {double}")
    public void the_response_should_reflect_the_updated_pet_weight(Double expectedWeight) {
        Double actualWeight = response.jsonPath().getDouble("weight");
        Assertions.assertEquals(expectedWeight, actualWeight);
    }
}