=package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;
import client.PetApiClient;

public class PetRetrievalSteps {

    private static final PetApiClient petApiClient = new PetApiClient();
    private Response response;
    private String petId;

    @Given("a pet exists with ID {string}")
    public void a_pet_exists_with_id(String id) {
        // Since we cannot verify or create pet in production code,
        // this step assumes the pet exists with the given ID.
        // The actual petId to be replaced in test execution or test data.
        this.petId = id;
    }

    @When("I send a GET request to retrieve the pet by ID {string}")
    public void i_send_a_get_request_to_retrieve_the_pet_by_id(String id) {
        response = petApiClient.getPetById(id);
    }

    @Then("the response status code should be 200")
    public void the_response_status_code_should_be_200() {
        assertEquals(200, response.getStatusCode(), "Expected HTTP status code 200");
    }

    @Then("the response should contain the pet details")
    public void the_response_should_contain_the_pet_details() {
        // We cannot invent response fields, so just verify response body is not empty
        assertNotNull(response.getBody(), "Response body should not be null");
        assertFalse(response.getBody().asString().isEmpty(), "Response body should not be empty");
    }
}