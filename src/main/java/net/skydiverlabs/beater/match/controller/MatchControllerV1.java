package net.skydiverlabs.beater.match.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import net.skydiverlabs.beater.match.domain.MatchConclusionDto;
import net.skydiverlabs.beater.match.domain.MatchCreateRequest;
import net.skydiverlabs.beater.match.domain.MatchDto;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface MatchControllerV1 {
    @Get("/{id}")
    HttpResponse<MatchDto> findMatch(
        @NotNull @PathVariable UUID id
    );

    @Post
    HttpResponse<MatchDto> createMatch(
        @NotNull @Body MatchCreateRequest createRequest
    );

    @Post("/{id}/conclude")
    HttpResponse<Boolean> concludeMatch(
        @NotNull @PathVariable UUID id,
        @NotNull @Body MatchConclusionDto conclusion
    );
}
