package demo.bdd.schemas.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class VideoGameResponse {

    @JsonProperty("id")
    private Integer id;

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
