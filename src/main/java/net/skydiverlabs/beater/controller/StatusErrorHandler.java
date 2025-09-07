package net.skydiverlabs.beater.controller;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Error;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.domain.request.RequestResultProblemDetails;
import net.skydiverlabs.beater.domain.request.exception.RequestException;

/**
 * Global error handler for converting exceptions into appropriate HTTP responses.
 *
 * @author Nico_ND1
 */
@Controller
public class StatusErrorHandler {
    /**
     * Handles EntityNotFoundException globally across the application. Converts the exception into a 404 Not Found HTTP
     * response
     *
     * @param request           The HTTP request that triggered the exception
     * @param notFoundException The exception that was thrown
     * @return HTTP 404 response with an error message
     */
    @Error(global = true)
    public HttpResponse<Object> handleNotFoundException(HttpRequest<?> request, EntityNotFoundException notFoundException) {
        return HttpResponse.status(HttpStatus.NOT_FOUND).body("Entity not found");
    }

    /**
     * Handles RequestException globally across the application. Converts the exception into a {@link RequestResult}
     * with {@link RequestResultProblemDetails} from {@link RequestException#buildProblemDetails()}.
     *
     * @param request          The HTTP request that triggered the exception
     * @param requestException The exception that was thrown
     * @return HTTP response with a RequestResult containing the problem
     */
    @Error(global = true, value = RequestException.class)
    public HttpResponse<RequestResult<Object>> handleRequestException(HttpRequest<?> request, RequestException requestException) {
        RequestResultProblemDetails problemDetails = requestException.buildProblemDetails()
            .instance(request.getPath())
            .build();
        return RequestResult.failure(problemDetails).toHttpResponse();
    }
}