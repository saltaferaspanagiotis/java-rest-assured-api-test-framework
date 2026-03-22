package demo.bdd.actions;

import demo.bdd.configuration.TestConfig;
import demo.bdd.enums.ApiPaths;
import demo.bdd.schemas.requests.AuthenticationRequest;
import demo.bdd.schemas.requests.VideoGameRequest;
import demo.bdd.utils.FailedRequestFilter;
import demo.bdd.utils.ScenarioContext;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class VideoGameAPIActions {

    @Autowired
    private TestConfig testConfig;

    @Autowired
    private ScenarioContext scenarioContext;

    //Request Specifications
    private RequestSpecification baseRequest() {
        return RestAssured.given()
                .baseUri(testConfig.getBaseUrl())
                .contentType(ContentType.JSON)
                .filter(new FailedRequestFilter());
    }

    private RequestSpecification authenticatedRequest() {
        return baseRequest()
                .header("Authorization", "Bearer " + scenarioContext.getToken());
    }

    //Data setup methods
    private VideoGameRequest validVideoGameRequestBody() {
        return VideoGameRequest.builder()
                .name("Test Game")
                .category("Platform")
                .rating("Mature")
                .releaseDate("2012-05-04")
                .reviewScore(85)
                .build();
    }

    private VideoGameRequest invalidVideoGameRequestBody() {
        return VideoGameRequest.builder()
                .category("Platform")
                .rating("Mature")
                .releaseDate("2012-05-04")
                .reviewScore(85)
                .build();
    }

    //API request methods
    public Response authenticate(String username, String password) {
        AuthenticationRequest request = AuthenticationRequest.builder()
                .username(username)
                .password(password)
                .build();
        return baseRequest()
                .body(request)
                .post(ApiPaths.AUTHENTICATE.getPath());
    }

    public Response getVideoGames() {
        return authenticatedRequest()
                .get(ApiPaths.VIDEO_GAME.getPath());
    }

    public Response getVideoGameById(String id) {
        return authenticatedRequest()
                .pathParam("id", id)
                .get(ApiPaths.VIDEO_GAME_BY_ID.getPath());
    }

    public Response createVideoGame(VideoGameRequest requestBody) {
        return authenticatedRequest()
                .body(requestBody)
                .post(ApiPaths.VIDEO_GAME.getPath());
    }

    public Response updateVideoGame(String id, VideoGameRequest requestBody) {
        return authenticatedRequest()
                .pathParam("id", id)
                .body(requestBody)
                .put(ApiPaths.VIDEO_GAME_BY_ID.getPath());
    }

    public Response deleteVideoGame(String id) {
        return authenticatedRequest()
                .pathParam("id", id)
                .delete(ApiPaths.VIDEO_GAME_BY_ID.getPath());
    }

    //Methods with predefined data for positive and negative scenarios
    public Response createVideoGameWithValidData() {
        return createVideoGame(validVideoGameRequestBody());
    }

    public Response createVideoGameWithMissingFields() {
        return createVideoGame(invalidVideoGameRequestBody());
    }

    public Response updateVideoGameWithValidData(String id) {
        return updateVideoGame(id, validVideoGameRequestBody());
    }

    public Response updateVideoGameWithMissingFields(String id) {
        return updateVideoGame(id, invalidVideoGameRequestBody());
    }
}
