package net.skydiverlabs.beater.domain.request.exception;

import io.micronaut.http.HttpStatus;
import net.skydiverlabs.beater.domain.request.RequestResultProblemDetails;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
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

    public @NotNull RequestResultProblemDetails.Builder buildProblemDetails() {
        RequestResultProblemDetails.Builder builder = RequestResultProblemDetails.builder(this.type, this.status);
        if (getCause() != null) {
            builder.detail(getCause().getMessage());
        }
        return builder;
    }
}
