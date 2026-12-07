=package steps;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

public class PetSteps {

    private static final String BASE_PATH = "/pet";
    private static final int EXISTING_PET_ID = 12345;

    private Response response;
    private int petId;

    @Given("a pet exists with ID {int}")
    public void a_pet_exists_with_id(Integer id) {
        // This step assumes the pet exists.
        // Since no API details for creation are provided, we rely on the pet existing in the system.
        this.petId = id;
    }

    @When("I retrieve the pet by ID {int}")
    public void i_retrieve_the_pet_by_id(Integer id) {
        this.response = given()
                .basePath(BASE_PATH)
                .when()
                .get("/" + id);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertEquals(expectedStatusCode.intValue(), response.getStatusCode(),
                "Expected HTTP status code does not match");
    }

    @Then("the response should contain the pet details for ID {int}")
    public void the_response_should_contain_the_pet_details_for_id(Integer expectedId) {
        Integer actualId = response.jsonPath().getInt("id");
        assertEquals(expectedId, actualId, "Pet ID in response does not match requested ID");
        // Additional pet detail assertions cannot be added due to missing API response details
    }
}