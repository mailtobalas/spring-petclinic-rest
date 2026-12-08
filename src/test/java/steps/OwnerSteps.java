=package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;
import api.PetApiClient;

public class OwnerSteps {

    private PetApiClient petApiClient = new PetApiClient();
    private Response response;
    private int petId;

    @Given("a pet with a valid ID exists in the system")
    public void a_pet_with_a_valid_id_exists_in_the_system() {
        // This step assumes petId is set externally or by test context.
        // No ID is invented here.
        // In practice, petId should be set by test setup or external fixture.
        // For now, this is a placeholder to indicate the precondition.
    }

    @When("I retrieve the pet by its ID")
    public void i_retrieve_the_pet_by_its_id() {
        response = petApiClient.getPetById(petId);
    }

    @When("I update the pet name to {string}")
    public void i_update_the_pet_name_to(String name) {
        petApiClient.setPetName(name);
    }

    @When("I update the pet weight to {double}")
    public void i_update_the_pet_weight_to(Double weight) {
        petApiClient.setPetWeight(weight);
    }

    @When("I submit the update request to {string} using PUT")
    public void i_submit_the_update_request_to_using_put(String endpoint) {
        response = petApiClient.updatePet(petId);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer statusCode) {
        assertEquals(statusCode.intValue(), response.getStatusCode());
    }

    @Then("the response should reflect the updated pet name {string}")
    public void the_response_should_reflect_the_updated_pet_name(String expectedName) {
        String actualName = response.jsonPath().getString("name");
        assertEquals(expectedName, actualName);
    }

    @Then("the response should reflect the updated pet weight {double}")
    public void the_response_should_reflect_the_updated_pet_weight(Double expectedWeight) {
        Double actualWeight = response.jsonPath().getDouble("weight");
        assertEquals(expectedWeight, actualWeight);
    }
}