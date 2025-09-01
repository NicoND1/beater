package net.skydiverlabs.beater.domain.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.http.HttpStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Nico_ND1
 */
@Introspected
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RequestResultProblemDetails(
    @NotNull String type,
    @NotNull HttpStatus status,
    @Nullable String title,
    @Nullable String detail,
    @Nullable String instance,
    @Nullable Map<String, String> extensions
) {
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

    public static @NotNull Builder builder(@NotNull String type, @NotNull HttpStatus status) {
        return new Builder(type, status);
    }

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
