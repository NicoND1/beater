package net.skydiverlabs.beater.match.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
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

}
