package net.skydiverlabs.beater.domain.request.exception;

import io.micronaut.http.HttpStatus;
import net.skydiverlabs.beater.controller.StatusErrorHandler;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.domain.request.RequestResultProblemDetails;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Base exception for {@link RequestResult} related problems. All exceptions will be automatically handled by
 * {@link StatusErrorHandler} and create a {@link RequestResult} containing the
 * {@link RequestResultProblemDetails problem details} through {@code buildProblemDetails()}.
 * <p>
 * The {@code type} is a string that uniquely identifies the type of problem. It is recommended to use a URI. By default
 * it will use the simplified class name.
 *
 * @author Nico_ND1
 */
public class RequestException extends RuntimeException {
    private final String type;
    private final HttpStatus status;

    public RequestException(@NotNull String type, @NotNull HttpStatus status) {
        this.type = type;
        this.status = status;
    }

    public RequestException(@NotNull HttpStatus status) {
        this.type = super.getClass().getName();
        this.status = status;
    }

    public RequestException() {
        this.type = super.getClass().getName();
        this.status = HttpStatus.INTERNAL_SERVER_ERROR;
    }

    public RequestException(@Nullable Throwable cause, @NotNull String type, @NotNull HttpStatus status) {
        super(cause);
        this.type = type;
        this.status = status;
    }

    public RequestException(@Nullable Throwable cause, @NotNull HttpStatus status) {
        super(cause);
        this.type = super.getClass().getName();
        this.status = status;
    }

    public RequestException(@Nullable Throwable cause) {
        super(cause);
        this.type = super.getClass().getName();
        this.status = HttpStatus.INTERNAL_SERVER_ERROR;
    }

    /**
     * Builds the {@link RequestResultProblemDetails} for this exception. The {@code type} and {@code status} are set
     * from the exception. If a cause is present, its message will be used as {@code detail}.
     *
     * @return a builder for {@link RequestResultProblemDetails}
     */
    public @NotNull RequestResultProblemDetails.Builder buildProblemDetails() {
        RequestResultProblemDetails.Builder builder = RequestResultProblemDetails.builder(this.type, this.status);
        if (getCause() != null) {
            builder.detail(getCause().getMessage());
        }
        return builder;
    }
}
