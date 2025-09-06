package net.skydiverlabs.beater.mirror.domain;

import io.micronaut.serde.annotation.Serdeable;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.domain.request.RequestResultProblemDetails;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * @author Nico_ND1
 */
@Serdeable
public class MirrorListRequestResult extends RequestResult<List<MirrorDto>> {
    public MirrorListRequestResult(@Nullable List<MirrorDto> data, @Nullable RequestResultProblemDetails problemDetails) {
        super(data, problemDetails);
    }

    public MirrorListRequestResult(@Nullable List<MirrorDto> data) {
        super(data);
    }

    public MirrorListRequestResult(@NotNull RequestResultProblemDetails problemDetails) {
        super(problemDetails);
    }
}
