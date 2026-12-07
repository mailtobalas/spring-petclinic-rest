=package steps;

import api.OwnerApiClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.*;

public class OwnerSteps {

    private final OwnerApiClient ownerApiClient = new OwnerApiClient();
    private Response response;
    private int petId;

    @Given("a pet with ID {int} exists")
    public void a_pet_with_id_exists(int id) {
        // The user requirement states pet ID 10 exists.
        // No creation or verification step is implemented here as per no-invention rule.
        this.petId = id;
    }

    @When("I retrieve the pet by ID {int}")
    public void i_retrieve_the_pet_by_id(int id) {
        response = ownerApiClient.getPetById(id);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(int expectedStatusCode) {
        assertEquals(expectedStatusCode, response.getStatusCode(), "Unexpected status code");
    }

    @Then("the response should contain the pet ID {int}")
    public void the_response_should_contain_the_pet_id(int expectedPetId) {
        Integer actualId = response.jsonPath().getInt("id");
        assertNotNull(actualId, "Response does not contain 'id' field");
        assertEquals(expectedPetId, actualId.intValue(), "Pet ID does not match");
    }

    @Then("the response should contain a pet name")
    public void the_response_should_contain_a_pet_name() {
        String name = response.jsonPath().getString("name");
        assertNotNull(name, "Response does not contain 'name' field");
        assertFalse(name.isEmpty(), "Pet name is empty");
    }

    @Then("the response should contain a pet status")
    public void the_response_should_contain_a_pet_status() {
        String status = response.jsonPath().getString("status");
        assertNotNull(status, "Response does not contain 'status' field");
        assertFalse(status.isEmpty(), "Pet status is empty");
    }
}