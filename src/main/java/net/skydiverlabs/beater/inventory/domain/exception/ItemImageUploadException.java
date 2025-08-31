package net.skydiverlabs.beater.inventory.domain.exception;

import io.micronaut.http.HttpStatus;
import net.skydiverlabs.beater.domain.request.RequestResultProblemDetails;
import net.skydiverlabs.beater.domain.request.exception.RequestException;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

/**
 * @author Nico_ND1
 */
public class ItemImageUploadException extends RequestException {
    private final String unityName;

    public ItemImageUploadException(@NotNull IOException cause, @NotNull String unityName) {
        super(cause, HttpStatus.BAD_REQUEST);
        this.unityName = unityName;
    }

    @Override
    public @NotNull RequestResultProblemDetails.Builder buildProblemDetails() {
        return super.buildProblemDetails().addExtension("unityName", this.unityName);
    }
}
