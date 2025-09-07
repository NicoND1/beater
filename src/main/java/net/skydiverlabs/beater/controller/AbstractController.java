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
public abstract class AbstractController {
    /**
     * Converts and wraps a data entity object into an HTTP response
     *
     * @param dataEntityObject The source data entity to convert
     * @param dtoConverter     Function to convert from entity to DTO
     * @param responseFunction Function to create HTTP response from DTO
     * @param <DEO>            Type of the data entity object
     * @param <DTO>            Type of the data transfer object
     * @return HTTP response containing the converted DTO
     * @deprecated Use {@link #successResult(Object, Function)} instead
     */
    @Deprecated
    protected <DEO, DTO extends DEO> @NotNull HttpResponse<DTO> response(
        @NotNull DEO dataEntityObject,
        @NotNull Function<DEO, DTO> dtoConverter,
        @NotNull Function<DTO, HttpResponse<DTO>> responseFunction
    ) {
        DTO dto = dtoConverter.apply(dataEntityObject);
        return responseFunction.apply(dto);
    }

    /**
     * Converts a data entity object into a successful {@link RequestResult} containing the corresponding DTO.
     *
     * @param dataEntityObject The source data entity to convert
     * @param dtoConverter     Function to convert from entity to DTO
     * @param <DEO>            Type of the data entity object
     * @param <DTO>            Type of the data transfer object
     * @return A successful RequestResult containing the converted DTO
     */
    protected <DEO, DTO extends DEO> @NotNull RequestResult<DTO> successResult(
        @NotNull DEO dataEntityObject,
        @NotNull Function<DEO, DTO> dtoConverter
    ) {
        DTO dto = dtoConverter.apply(dataEntityObject);
        return RequestResult.success(dto);
    }

    /**
     * Creates a successful {@link RequestResult} containing the provided data.
     *
     * @param data The data to include in the success result
     * @param <T>  Type of the data
     * @return A successful RequestResult containing the data
     */
    protected <T> @NotNull RequestResult<T> successResult(@NotNull T data) {
        return RequestResult.success(data);
    }

    /**
     * Creates an empty successful {@link RequestResult} with no data.
     *
     * @param <T> Type of the data
     * @return An empty successful RequestResult
     */
    protected <T> @NotNull RequestResult<T> emptySuccessResult() {
        return RequestResult.emptySuccess();
    }

    /**
     * Creates a failure RequestResult with the provided {@link RequestResultProblemDetails problem details}.
     *
     * @param problemDetails Details of the problem causing the failure
     * @param <T>            Type of the data
     * @return A failure RequestResult containing the problem details
     */
    protected <T> @NotNull RequestResult<T> failureResult(@NotNull RequestResultProblemDetails problemDetails) {
        return RequestResult.failure(problemDetails);
    }
}
