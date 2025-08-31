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
 * Global error handler for HTTP status errors Provides centralized error handling for the application Converts
 * exceptions into appropriate HTTP responses
 */
@Controller
public class StatusErrorHandler {

    /**
     * Default constructor for dependency injection Required for framework initialization
     */
    @SuppressWarnings("unused")
    public StatusErrorHandler() {
    }

    /**
     * Handles EntityNotFoundException globally across the application Converts the exception into a 404 Not Found HTTP
     * response
     *
     * @param request           The HTTP request that triggered the exception
     * @param notFoundException The exception that was thrown
     * @return HTTP 404 response with an error message
     */
    @Error(global = true)
    @SuppressWarnings("unused")
    public HttpResponse<Object> handleNotFoundException(HttpRequest<?> request, EntityNotFoundException notFoundException) {
        return HttpResponse.status(HttpStatus.NOT_FOUND).body("Entity not found");
    }

    @Error(global = true, value = RequestException.class)
    public HttpResponse<RequestResult<Object>> handleRequestException(HttpRequest<?> request, RequestException requestException) {
        RequestResultProblemDetails problemDetails = requestException.buildProblemDetails()
            .instance(request.getPath())
            .build();
        return RequestResult.failure(problemDetails).toHttpResponse();
    }
}