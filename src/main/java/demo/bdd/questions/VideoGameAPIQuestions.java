package demo.bdd.questions;

import demo.bdd.schemas.responses.ErrorResponse;
import demo.bdd.schemas.responses.VideoGameResponse;
import io.restassured.response.Response;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.List;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.junit.jupiter.api.Assertions.*;

@Component
@Scope("prototype")
public class VideoGameAPIQuestions {

    public void checkResponseStatus(Response response, int expectedStatus) {
        assertEquals(expectedStatus, response.getStatusCode(),
                "Expected status " + expectedStatus + " but got " + response.getStatusCode());
    }

    public void checkResponseSchema(Response response, String schemaName) {
        response.then().assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/" + schemaName + ".json"));
    }

    public void checkResponseSchemaByDeserialization(Response response, String schemaName) {
        switch (schemaName){
            case "videoGameListResponse":
                assertNotNull(response.jsonPath().getList("", VideoGameResponse.class));
                break;
            case "videoGameResponse":
                assertNotNull(response.as(VideoGameResponse.class));
                break;
            case "errorResponse":
                assertNotNull(response.as(ErrorResponse.class));
                break;
            default:
                throw new IllegalArgumentException("Unsupported schema: " + schemaName);
        }
    }

    public void checkResponseContainsErrorMessage(Response response, String expectedMessage) {
        String body = response.getBody().asString().toLowerCase();
        assertTrue(body.contains(expectedMessage.toLowerCase()),
                "Expected response body to contain '" + expectedMessage + "' but got: " + body);
    }

    public void checkResponseContainsVideoGameList(Response response) {
        List<VideoGameResponse> games = response.jsonPath().getList("", VideoGameResponse.class);
        assertFalse(games.isEmpty(), "Expected a non-empty list of video games");
    }

    public void checkResponseContainsVideoGameDetails(Response response, String id) {
        VideoGameResponse game = response.as(VideoGameResponse.class);
        assertNotNull(game, "Expected a video game object but got null");
        assertEquals(Integer.parseInt(id), game.getId(),
                "Expected video game with id " + id + " but got id " + game.getId());
        assertFalse(game.getName().isEmpty());
        assertFalse(game.getCategory().isEmpty());
        assertFalse(game.getReleaseDate().isEmpty());
        assertFalse(game.getRating().isEmpty());
        assertFalse(game.getReviewScore() < 0 || game.getReviewScore() > 100);
    }
}
