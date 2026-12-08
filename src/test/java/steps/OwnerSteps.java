=// Existing imports and package declaration preserved

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import api.OwnerApiClient;

public class OwnerSteps {

    private OwnerApiClient ownerApiClient = new OwnerApiClient();
    private Response response;
    private int ownerId;

    // Existing step definitions preserved

    @Given("an existing owner with ID {int}")
    public void an_existing_owner_with_id(Integer id) {
        this.ownerId = id;
        // Optionally verify owner existence if existing step supports it
    }

    @When("I send a GET request to \"/api/owners/{int}/pets\"")
    public void i_send_a_get_request_to_owner_pets_endpoint(Integer id) {
        response = ownerApiClient.getPetsByOwnerId(id);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        response.then().statusCode(expectedStatusCode);
    }

    @Then("the response should contain only pets belonging to owner ID {int}")
    public void the_response_should_contain_only_pets_belonging_to_owner_id(Integer expectedOwnerId) {
        response.then().body("pets.ownerId", everyItem(equalTo(expectedOwnerId)));
    }

    @Then("each pet should have a valid ID, name, birth date, and pet type")
    public void each_pet_should_have_valid_fields() {
        response.then().body("pets", not(empty()));
        response.then().body("pets.id", everyItem(notNullValue()));
        response.then().body("pets.name", everyItem(not(isEmptyOrNullString())));
        response.then().body("pets.birthDate", everyItem(matchesPattern("\\d{4}-\\d{2}-\\d{2}")));
        response.then().body("pets.type", everyItem(not(isEmptyOrNullString())));
    }

    // Existing step definitions preserved
}