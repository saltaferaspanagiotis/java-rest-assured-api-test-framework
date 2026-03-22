package demo.bdd.utils;


import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FailedRequestFilter implements Filter {
    private static final Logger logger = Logger.getLogger(FailedRequestFilter.class.getName());

    @Override
    public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec, FilterContext ctx) {
        Response response = ctx.next(requestSpec, responseSpec);
        if (response.statusCode() >= 400) {
            logger.log(Level.INFO, String.format("Method: %s%nURI: %s%nStatus Code: %s%nStatus Line: %s", requestSpec.getMethod(), requestSpec.getURI(), response.getStatusCode(), response.getStatusLine()));
        }
        return response;
    }
}
