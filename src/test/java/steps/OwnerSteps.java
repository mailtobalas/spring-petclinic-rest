=package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;
import client.PetApiClient;

public class RetrievePetByIdSteps {

    private static final PetApiClient petApiClient = new PetApiClient();
    private Response response;
    private String petId;

    @Given("a pet exists with ID {string}")
    public void a_pet_exists_with_id(String petId) {
        // Since no details on how to ensure pet existence are provided,
        // we only store the petId for use in the GET request.
        this.petId = petId;
    }

    @When("I send a GET request to retrieve the pet by ID {string}")
    public void i_send_a_get_request_to_retrieve_the_pet_by_id(String petId) {
        response = petApiClient.getPetById(petId);
    }

    @Then("the response status code should be 200")
    public void the_response_status_code_should_be_200() {
        assertEquals(200, response.getStatusCode(), "Expected HTTP status code 200");
    }

    @Then("the response should contain the pet details")
    public void the_response_should_contain_the_pet_details() {
        // Since no response fields are specified, only assert that the body is not empty
        assertNotNull(response.getBody(), "Response body should not be null");
        assertFalse(response.getBody().asString().isEmpty(), "Response body should not be empty");
    }
}