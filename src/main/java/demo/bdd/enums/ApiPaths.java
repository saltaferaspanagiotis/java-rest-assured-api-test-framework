package demo.bdd.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ApiPaths {

    // Authentication
    AUTHENTICATE("/api/authenticate"),

    // Video Games V1
    VIDEO_GAME("/api/videogame"),
    VIDEO_GAME_BY_ID("/api/videogame/{id}"),

    // Video Games V2
    VIDEO_GAME_V2("/api/v2/videogame"),
    VIDEO_GAME_BY_ID_V2("/api/v2/videogame/{id}");

    private final String path;
}
