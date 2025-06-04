package net.skydiverlabs.beater.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.security.annotation.Secured;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

/**
 * Base controller class providing common functionality for all REST controllers
 * Implements security and response handling mechanisms
 * Secured with API role requirement
 */
@Secured("ROLE_API")
@SuppressWarnings("unused")
public abstract class AbstractController {

    /**
     * Default constructor for subclassing and injection.
     */
    public AbstractController() {}

    /**
     * Converts and wraps a data entity object into an HTTP response
     * @param dataEntityObject The source data entity to convert
     * @param dtoConverter Function to convert from entity to DTO
     * @param responseFunction Function to create HTTP response from DTO
     * @return HTTP response containing the converted DTO
     * @param <DEO> Type of the data entity object
     * @param <DTO> Type of the data transfer object
     */
    protected <DEO, DTO extends DEO> @NotNull HttpResponse<DTO> response(
        @NotNull DEO dataEntityObject,
        @NotNull Function<DEO, DTO> dtoConverter,
        @NotNull Function<DTO, HttpResponse<DTO>> responseFunction
    ) {
        DTO dto = dtoConverter.apply(dataEntityObject);
        return responseFunction.apply(dto);
    }
}
