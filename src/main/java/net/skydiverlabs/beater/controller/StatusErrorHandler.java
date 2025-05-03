package net.skydiverlabs.beater.controller;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Error;
import jakarta.persistence.EntityNotFoundException;

/**
 * @author Nico_ND1
 */
@Controller
public class StatusErrorHandler {
    @Error(global = true)
    public HttpResponse<Object> handleNotFoundException(HttpRequest<?> request, EntityNotFoundException notFoundException) {
        return HttpResponse.status(HttpStatus.NOT_FOUND).body("Entity not found");
    }
}
