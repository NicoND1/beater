package net.skydiverlabs.beater.player.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.player.domain.PlayerDto;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * REST controller interface for player management operations
 * Provides endpoints for creating and retrieving player information
 */
@SuppressWarnings("unused")
public interface PlayerControllerV1 {
    /**
     * Retrieves a player by their unique identifier
     * @param id The UUID of the player to find
     * @return HTTP response containing the player data or 404 if not found
     */
    @Get("/{id}")
    @Operation(summary = "Finds a player by ID")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDto.class)))
    @ApiResponse(
        responseCode = "404",
        description = "Player not found"
    )
    RequestResult<PlayerDto> find(
        @NotNull @PathVariable UUID id
    );

    /**
     * Retrieves a player by their display name
     * @param name The name of the player to find
     * @return HTTP response containing the player data or 404 if not found
     */
    @Get("/name/{name}")
    @Operation(summary = "Finds a player by name")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDto.class)))
    @ApiResponse(
        responseCode = "404",
        description = "Player not found"
    )
    RequestResult<PlayerDto> find(
        @NotNull @PathVariable String name
    );

    /**
     * Creates a new player with the given name
     * @param name The name for the new player
     * @return HTTP response containing the created player data or 409 if name exists
     */
    @Post
    @Operation(summary = "Creates a new player")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDto.class)))
    @ApiResponse(
        responseCode = "409",
        description = "Player name already exists"
    )
    RequestResult<PlayerDto> create(
        @NotNull @Body @Parameter(description = "Name of the player") String name
    );
}
