package demo.bdd.utils;

import io.restassured.response.Response;
import org.springframework.stereotype.Component;

@Component
public class ScenarioContext {
    private final ThreadLocal<Response> response;
    private final ThreadLocal<String> token;

    public ScenarioContext() {
        response = ThreadLocal.withInitial(() -> null);
        token = ThreadLocal.withInitial(() -> null);
    }

    public void setResponse(Response actualResponse) {
        response.set(actualResponse);
    }

    public Response getResponse() {
        return response.get();
    }

    public void setToken(String authToken) {
        token.set(authToken);
    }

    public String getToken() {
        return token.get();
    }
}
