package net.skydiverlabs.beater.domain.request;

import io.micronaut.http.HttpResponse;
import io.micronaut.serde.annotation.Serdeable;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/**
 * An implementation of RFC 7807 (Problem Details for HTTP APIs) that can either hold a successful result with data of
 * type T or an error result with {@link RequestResultProblemDetails problem details}.
 * <p>
 * The implementation is further completed with RFC 9457 (Problem Details for HTTP APIs - Extension for Multiple
 * Errors).
 * <p>
 * The {@code isSuccess()} is defined by the presence of {@link #problemDetails}.
 *
 * @author Nico_ND1
 */
@Serdeable
@ToString
public class RequestResult<T> {
    private T data;
    private RequestResultProblemDetails problemDetails;

    /**
     * Creates a new {@link RequestResult} instance. Exactly one of {@code data} or {@code problemDetails} must be
     * non-null.
     *
     * @param data           the data of a successful result, or null if this is an successful but empty result
     * @param problemDetails the problem details of an error result, or null if this is a successful result
     * @throws IllegalArgumentException if both {@code data} and {@code problemDetails} are non-null
     */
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

    /**
     * Returns the data of a successful result, or throws an {@link IllegalStateException} if this is an error result.
     *
     * @return the data of a successful result, or null if this is a successful but empty result
     * @throws IllegalStateException if this is an error result
     */
    public @Nullable T data() {
        if (!isSuccess()) {
            throw new IllegalStateException("No data present in error result");
        }
        return this.data;
    }

    /**
     * Alias for {@link #data()} (used for deserialization since Micronaut can't handle lombok too well).
     *
     * @return the data of a successful result, or null if this is a successful but empty result
     * @see #data()
     */
    public @Nullable T getData() {
        return data();
    }

    /**
     * Sets the data of a successful result (used for deserialization since Micronaut can't handle lombok too well).
     *
     * @param data the data of a successful result, or null if this is a successful but empty result
     * @throws IllegalStateException if this is an error result
     */
    public void setData(@Nullable T data) {
        if (!isSuccess()) {
            throw new IllegalStateException("Cannot set data on an error result");
        }

        this.data = data;
    }

    /**
     * Returns the data of a successful non-empty result.
     *
     * @return the data of a successful non-empty result
     * @throws IllegalStateException if this is an error result
     * @throws NullPointerException  if this is a successful but empty result
     */
    public @NotNull T requireData() {
        if (!isSuccess()) {
            throw new IllegalStateException("No data present in error result");
        }

        if (this.data == null) {
            throw new NullPointerException("Only empty data present in successful result");
        }
        return this.data;
    }

    /**
     * Returns an {@link Optional} containing the data of a successful result, or an empty {@link Optional} if this is a
     * successful but empty result.
     *
     * @return an {@link Optional} containing the data of a successful result, or an empty {@link Optional} if this is
     * @throws IllegalStateException if this is an error result
     */
    public @NotNull Optional<T> findData() {
        if (!isSuccess()) {
            throw new IllegalStateException("No data present in error result");
        }
        return Optional.ofNullable(this.data);
    }

    /**
     * Returns true if this is a successful result (i.e. {@link #problemDetails} is null).
     *
     * @return true if this is a successful result
     */
    public boolean isSuccess() {
        return this.problemDetails == null;
    }

    /**
     * Returns the {@link RequestResultProblemDetails problem details} of an error result.
     *
     * @return the {@link RequestResultProblemDetails problem details} of an error result
     * @throws IllegalStateException if this is a successful result
     */
    public @NotNull RequestResultProblemDetails requireProblemDetails() {
        if (isSuccess()) {
            throw new IllegalStateException("No problemDetails present in successful result");
        }
        return this.problemDetails;
    }

    /**
     * Returns the {@link RequestResultProblemDetails problem details} of an error result, or null if this is a
     * successful result. (used for serialization since Micronaut can't handle lombok too well)
     *
     * @return the {@link RequestResultProblemDetails problem details} of an error result, or null if this is a
     */
    public @Nullable RequestResultProblemDetails getProblemDetails() {
        return this.problemDetails;
    }

    /**
     * Sets the {@link RequestResultProblemDetails problem details} of an error result (used for deserialization since
     * Micronaut can't handle lombok too well).
     *
     * @param problemDetails the {@link RequestResultProblemDetails problem details} of an error result, or null if this
     *                       is a successful result
     * @throws IllegalStateException if this is a successful result
     */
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

    /**
     * Creates a new successful {@link RequestResult} with the given data.
     *
     * @param data the data of the successful result, or null if this is a successful but empty result
     * @param <T>  the type of the data
     * @return a new successful {@link RequestResult} with the given data
     */
    public static <T> @NotNull RequestResult<T> success(@Nullable T data) {
        return new RequestResult<>(data, null);
    }

    /**
     * Creates a new successful {@link RequestResult} with no data.
     *
     * @param <T> the type of the data
     * @return a new successful {@link RequestResult} with no data
     */
    public static <T> @NotNull RequestResult<T> emptySuccess() {
        return new RequestResult<>(null, null);
    }

    /**
     * Creates a new failed {@link RequestResult} with the given {@link RequestResultProblemDetails problem details}.
     *
     * @param problemDetails the {@link RequestResultProblemDetails problem details} of the failed result
     * @param <T>            the type of the data
     * @return a new failed {@link RequestResult} with the given {@link RequestResultProblemDetails problem details}
     */
    public static <T> @NotNull RequestResult<T> failure(@NotNull RequestResultProblemDetails problemDetails) {
        return new RequestResult<>(null, problemDetails);
    }

    /**
     * Creates a new failed {@link RequestResult} with the given {@link RequestResultProblemDetails.Builder}.
     *
     * @param problemDetailsBuilder the {@link RequestResultProblemDetails.Builder} to build the problem details from
     * @param <T>                   the type of the data
     * @return a new failed {@link RequestResult} with the given {@link RequestResultProblemDetails.Builder}
     */
    public static <T> @NotNull RequestResult<T> failure(@NotNull RequestResultProblemDetails.Builder problemDetailsBuilder) {
        return failure(problemDetailsBuilder.build());
    }
}
