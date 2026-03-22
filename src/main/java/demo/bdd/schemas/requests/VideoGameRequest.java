package demo.bdd.schemas.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class VideoGameRequest {

    @JsonProperty("name")
    private String name;

    @JsonProperty("category")
    private String category;

    @JsonProperty("rating")
    private String rating;

    @JsonProperty("releaseDate")
    private String releaseDate;

    @JsonProperty("reviewScore")
    private Integer reviewScore;
}
