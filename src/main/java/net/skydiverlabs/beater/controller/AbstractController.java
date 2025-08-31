package net.skydiverlabs.beater.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.security.annotation.Secured;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.domain.request.RequestResultProblemDetails;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

/**
 * Base controller class providing common functionality for all REST controllers Implements security and response
 * handling mechanisms Secured with API role requirement
 */
@Secured("ROLE_API")
@SuppressWarnings("unused")
public abstract class AbstractController {

    /**
     * Default constructor for subclassing and injection.
     */
    public AbstractController() {
    }

    /**
     * Converts and wraps a data entity object into an HTTP response
     *
     * @param dataEntityObject The source data entity to convert
     * @param dtoConverter     Function to convert from entity to DTO
     * @param responseFunction Function to create HTTP response from DTO
     * @param <DEO>            Type of the data entity object
     * @param <DTO>            Type of the data transfer object
     * @return HTTP response containing the converted DTO
     */
    protected <DEO, DTO extends DEO> @NotNull HttpResponse<DTO> response(
        @NotNull DEO dataEntityObject,
        @NotNull Function<DEO, DTO> dtoConverter,
        @NotNull Function<DTO, HttpResponse<DTO>> responseFunction
    ) {
        DTO dto = dtoConverter.apply(dataEntityObject);
        return responseFunction.apply(dto);
    }

    protected <DEO, DTO extends DEO> @NotNull RequestResult<DTO> successResult(
        @NotNull DEO dataEntityObject,
        @NotNull Function<DEO, DTO> dtoConverter
    ) {
        DTO dto = dtoConverter.apply(dataEntityObject);
        return RequestResult.success(dto);
    }

    protected <T> @NotNull RequestResult<T> successResult(@NotNull T data) {
        return RequestResult.success(data);
    }

    protected <T> @NotNull RequestResult<T> emptySuccessResult() {
        return RequestResult.emptySuccess();
    }

    protected <T> @NotNull RequestResult<T> failureResult(@NotNull RequestResultProblemDetails problemDetails) {
        return RequestResult.failure(problemDetails);
    }
}
