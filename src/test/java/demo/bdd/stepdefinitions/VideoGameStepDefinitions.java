package demo.bdd.stepdefinitions;

import demo.bdd.actions.VideoGameAPIActions;
import demo.bdd.schemas.responses.AuthenticationResponse;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class VideoGameStepDefinitions extends ConfigStepDefinitions {

    @Given("the user is authenticated with a valid token")
    public void theUserIsAuthenticatedWithAValidToken() {
        scenarioContext.setResponse(videoGameAPIActions.authenticate(
                videoGameConfig.getAuthenticatedUser().getUsername(),
                videoGameConfig.getAuthenticatedUser().getPassword()
        ));
        scenarioContext.setToken(scenarioContext.getResponse().as(AuthenticationResponse.class).getToken());
    }

    @Given("the user sets an invalid token")
    public void theUserSetsAnInvalidToken() {
        scenarioContext.setToken("eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTc2NzI3Nzk0NywiZXhwIjoxNzY3MjgxNTQ3fQ.W9tjHxpuwl0LlKJI8Fie-FDbcpUlhQskq-xqIaJTHXU");
    }

    @When("the user sends a POST authentication request with invalid credentials")
    public void theUserSendsAPostAuthenticationRequestWithInvalidCredentials() {
        scenarioContext.setResponse(videoGameAPIActions.authenticate(
                videoGameConfig.getAuthenticatedUser().getUsername()
                , "invalid_password"));
    }

    @When("the user sends a GET request to retrieve video games")
    public void theUserSendsAGetRequestToRetrieveVideoGames() {
        scenarioContext.setResponse(videoGameAPIActions.getVideoGames());
    }

    @When("the user sends a GET request to retrieve video game with id {string}")
    public void theUserSendsAGetRequestToRetrieveVideoGameWithId(String id) {
        scenarioContext.setResponse(videoGameAPIActions.getVideoGameById(id));
    }

    @When("the user sends a POST request to create a video game with valid data")
    public void theUserSendsAPostRequestToCreateAVideoGameWithValidData() {
        scenarioContext.setResponse(videoGameAPIActions.createVideoGameWithValidData());
    }

    @When("the user sends a POST request to create a video game with missing required fields")
    public void theUserSendsAPostRequestToCreateAVideoGameWithMissingRequiredFields() {
        scenarioContext.setResponse(videoGameAPIActions.createVideoGameWithMissingFields());
    }

    @When("the user sends a PUT request to update video game with id {string} with valid data")
    public void theUserSendsAPutRequestToUpdateVideoGameWithIdWithValidData(String id) {
        scenarioContext.setResponse(videoGameAPIActions.updateVideoGameWithValidData(id));
    }

    @When("the user sends a PUT request to update video game with id {string} with missing required fields")
    public void theUserSendsAPutRequestToUpdateVideoGameWithIdWithMissingRequiredFields(String id) {
        scenarioContext.setResponse(videoGameAPIActions.updateVideoGameWithMissingFields(id));
    }

    @When("the user sends a DELETE request to delete video game with id {string}")
    public void theUserSendsADeleteRequestToDeleteVideoGameWithId(String id) {
        scenarioContext.setResponse(videoGameAPIActions.deleteVideoGame(id));
    }

    @Then("response status is {int}")
    public void responseStatusIs(int expectedStatus) {
        videoGameAPIQuestions.checkResponseStatus(scenarioContext.getResponse(), expectedStatus);
    }

    @And("the response schema should match {string}")
    public void theResponseSchemaShouldMatch(String schemaName) {
        videoGameAPIQuestions.checkResponseSchema(scenarioContext.getResponse(), schemaName);
    }

    @And("response body contains error message {string}")
    public void responseBodyContainsErrorMessage(String expectedMessage) {
        videoGameAPIQuestions.checkResponseContainsErrorMessage(scenarioContext.getResponse(), expectedMessage);
    }

    @And("response body contains a list of video games")
    public void responseBodyContainsAListOfVideoGames() {
        videoGameAPIQuestions.checkResponseContainsVideoGameList(scenarioContext.getResponse());
    }

    @And("response body contains video game details for id {string}")
    public void responseBodyContainsVideoGameDetailsForId(String id) {
        videoGameAPIQuestions.checkResponseContainsVideoGameDetails(scenarioContext.getResponse(), id);
    }
}
