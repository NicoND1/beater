package net.skydiverlabs.beater.domain.request;

import io.micronaut.http.HttpResponse;
import io.micronaut.serde.annotation.Serdeable;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
@Serdeable
@ToString
public class RequestResult<T> {
    private T data;
    private RequestResultProblemDetails problemDetails;

    public RequestResult(@Nullable T data, @Nullable RequestResultProblemDetails problemDetails) {
        if (data != null && problemDetails != null) {
            throw new IllegalArgumentException("Both data and problemDetails cannot be non-null");
        }

        this.data = data;
        this.problemDetails = problemDetails;
    }

    public RequestResult(@Nullable T data) {
        this(data, null);
    }

    public RequestResult(@NotNull RequestResultProblemDetails problemDetails) {
        this(null, problemDetails);
    }

    public @Nullable T data() {
        if (!isSuccess()) {
            throw new IllegalStateException("No data present in error result");
        }
        return this.data;
    }

    public @Nullable T getData() {
        return data();
    }

    public void setData(@Nullable T data) {
        if (!isSuccess()) {
            throw new IllegalStateException("Cannot set data on an error result");
        }

        this.data = data;
    }

    public @NotNull T requireData() {
        if (!isSuccess()) {
            throw new IllegalStateException("No data present in error result");
        }

        if (this.data == null) {
            throw new NullPointerException("Only empty data present in successful result");
        }
        return this.data;
    }

    public @NotNull Optional<T> findData() {
        if (!isSuccess()) {
            throw new IllegalStateException("No data present in error result");
        }
        return Optional.ofNullable(this.data);
    }

    public boolean isSuccess() {
        return this.problemDetails == null;
    }

    public @NotNull RequestResultProblemDetails requireProblemDetails() {
        if (isSuccess()) {
            throw new IllegalStateException("No problemDetails present in successful result");
        }
        return this.problemDetails;
    }

    public @Nullable RequestResultProblemDetails getProblemDetails() {
        return this.problemDetails;
    }

    public void setProblemDetails(@Nullable RequestResultProblemDetails problemDetails) {
        if (this.data != null) {
            throw new IllegalStateException("Cannot set problemDetails on a successful result");
        }

        this.problemDetails = problemDetails;
    }

    /**
     * Creates a 200 OK {@link HttpResponse} containing this {@link RequestResult}.
     * <p>
     * Since the Micronaut HTTP client isn't properly capable of handling 4xx/5xx responses that may be expected, we
     * always return 200 OK here. The underlying {@link RequestResult#problemDetails} can then be inspected to determine
     * what the actual status in case of failure is.
     *
     * @return a 200 OK {@link HttpResponse} containing this {@link RequestResult}
     */
    public @NotNull HttpResponse<RequestResult<T>> toHttpResponse() {
        return HttpResponse.ok(this);
    }

    public static <T> @NotNull RequestResult<T> success(@Nullable T data) {
        return new RequestResult<>(data, null);
    }

    public static <T> @NotNull RequestResult<T> emptySuccess() {
        return new RequestResult<>(null, null);
    }

    public static <T> @NotNull RequestResult<T> failure(@NotNull RequestResultProblemDetails problemDetails) {
        return new RequestResult<>(null, problemDetails);
    }

    public static <T> @NotNull RequestResult<T> failure(@NotNull RequestResultProblemDetails.Builder problemDetailsBuilder) {
        return failure(problemDetailsBuilder.build());
    }
}
