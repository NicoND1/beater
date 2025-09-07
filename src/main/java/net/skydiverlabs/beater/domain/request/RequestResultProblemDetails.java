package net.skydiverlabs.beater.domain.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.micronaut.http.HttpStatus;
import io.micronaut.serde.annotation.Serdeable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/**
 * Standardized format for returning error details in HTTP responses, following RFC 7807.
 * <p>
 * Extensions can be added to provide additional context-specific information.
 *
 * @author Nico_ND1
 */
@Serdeable
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RequestResultProblemDetails {
    private @NotNull String type;
    private @NotNull HttpStatus status;
    private @Nullable String title;
    private @Nullable String detail;
    private @Nullable String instance;
    private @Nullable Map<String, String> extensions;

    public RequestResultProblemDetails(
        @NotNull String type,
        @NotNull HttpStatus status,
        @Nullable String title,
        @Nullable String detail,
        @Nullable String instance,
        @Nullable Map<String, String> extensions
    ) {
        this.type = type;
        this.status = status;
        this.title = title;
        this.detail = detail;
        this.instance = instance;
        this.extensions = extensions;
    }

    /**
     * For serialization only
     */
    @ApiStatus.Internal
    public RequestResultProblemDetails() {
        this.type = "initializing";
        this.status = HttpStatus.I_AM_A_TEAPOT;
    }

    /**
     * Generates a concise string representation of the problem details for logging purposes.
     *
     * @return A string summarizing the status, type, and detail of the problem.
     */
    public @NotNull String logString() {
        if (this.detail != null) {
            return String.format(
                "(Status: %s, Type: %s, Detail: %s)",
                this.status.getReason(), this.type, this.detail
            );
        }

        return String.format(
            "(Status: %s, Type: %s)",
            this.status.getReason(), this.type
        );
    }

    /**
     * Creates a new builder for constructing a RequestResultProblemDetails instance.
     *
     * @param type   A (URI) reference that identifies the problem type.
     * @param status The HTTP status code associated with the problem.
     * @return A builder instance for fluent construction of RequestResultProblemDetails.
     */
    public static @NotNull Builder builder(@NotNull String type, @NotNull HttpStatus status) {
        return new Builder(type, status);
    }

    public @NotNull String type() {
        return type;
    }

    public @NotNull HttpStatus status() {
        return status;
    }

    public @Nullable String title() {
        return title;
    }

    public @Nullable String detail() {
        return detail;
    }

    public @Nullable String instance() {
        return instance;
    }

    public @Nullable Map<String, String> extensions() {
        return extensions;
    }

    @ApiStatus.Internal
    public @NotNull String getType() {
        return type;
    }

    @ApiStatus.Internal
    public void setType(@NotNull String type) {
        this.type = type;
    }

    @ApiStatus.Internal
    public @NotNull HttpStatus getStatus() {
        return status;
    }

    @ApiStatus.Internal
    public void setStatus(@NotNull HttpStatus status) {
        this.status = status;
    }

    @ApiStatus.Internal
    public @Nullable String getTitle() {
        return title;
    }

    @ApiStatus.Internal
    public void setTitle(@Nullable String title) {
        this.title = title;
    }

    @ApiStatus.Internal
    public @Nullable String getDetail() {
        return detail;
    }

    @ApiStatus.Internal
    public void setDetail(@Nullable String detail) {
        this.detail = detail;
    }

    @ApiStatus.Internal
    public @Nullable String getInstance() {
        return instance;
    }

    @ApiStatus.Internal
    public void setInstance(@Nullable String instance) {
        this.instance = instance;
    }

    @ApiStatus.Internal
    public @Nullable Map<String, String> getExtensions() {
        return extensions;
    }

    @ApiStatus.Internal
    public void setExtensions(@Nullable Map<String, String> extensions) {
        this.extensions = extensions;
    }

    @SuppressWarnings("UnusedReturnValue")
    public static class Builder {
        private String type;
        private HttpStatus status;
        private String title;
        private String detail;
        private String instance;
        private Map<String, String> extensions;

        private Builder(@NotNull String type, @NotNull HttpStatus status) {
            this.type = type;
            this.status = status;
        }

        public Builder type(@NotNull String type) {
            this.type = type;
            return this;
        }

        public Builder status(@NotNull HttpStatus status) {
            this.status = status;
            return this;
        }

        public Builder title(@Nullable String title) {
            this.title = title;
            return this;
        }

        public Builder detail(@Nullable String detail) {
            this.detail = detail;
            return this;
        }

        public Builder instance(@Nullable String instance) {
            this.instance = instance;
            return this;
        }

        public Builder extensions(@Nullable Map<String, String> extensions) {
            this.extensions = extensions;
            return this;
        }

        public Builder addExtension(@NotNull String key, @Nullable String value) {
            if (this.extensions == null) {
                this.extensions = new HashMap<>();
            }
            this.extensions.put(key, value);
            return this;
        }

        public @NotNull RequestResultProblemDetails build() {
            return new RequestResultProblemDetails(this.type, this.status, this.title, this.detail, this.instance, this.extensions);
        }
    }
}
