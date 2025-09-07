package net.skydiverlabs.beater.inventory.controller;

import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.transaction.annotation.Transactional;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.inventory.domain.InventoryDto;
import net.skydiverlabs.beater.inventory.domain.InventoryItemDto;
import net.skydiverlabs.beater.inventory.domain.InventorySlotDto;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * REST controller interface for inventory management operations. Provides endpoints for managing items and equipment in
 * player inventories
 */
public interface InventoryControllerV1 {

    /**
     * Retrieves an inventory by its unique identifier
     *
     * @param id The UUID of the inventory to find
     * @return {@link RequestResult} containing the inventory data
     */
    @Get("/{id}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    RequestResult<InventoryDto> find(
        @NotNull @PathVariable UUID id
    );

    /**
     * Retrieves an inventory associated with a specific player
     *
     * @param playerId The UUID of the player whose inventory to find
     * @return {@link RequestResult} containing the inventory data
     */
    @Get("/player/{playerId}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    RequestResult<InventoryDto> findByPlayer(
        @NotNull @PathVariable UUID playerId
    );

    /**
     * Adds a specified amount of an item to an inventory
     *
     * @param id     The inventory UUID
     * @param name   The item name to add
     * @param amount The quantity to add
     * @return {@link RequestResult} containing the added item data
     */
    @Post("/{id}/items/{name}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryItemDto.class)))
    RequestResult<InventoryItemDto> addItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name,
        @NotNull @Body Integer amount
    );

    /**
     * Removes an item from an inventory
     *
     * @param id   The inventory UUID
     * @param name The item name to remove
     * @return {@link RequestResult} containing the removed item data
     */
    @Delete("/{id}/items/{name}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryItemDto.class)))
    RequestResult<InventoryItemDto> removeItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name
    );

    /**
     * Sets the amount of a specific item in an inventory
     *
     * @param id     The inventory UUID
     * @param name   The item name
     * @param amount The new amount to set
     * @return {@link RequestResult} containing the updated item data
     */
    @Post("/{id}/items/{name}/amount")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    RequestResult<InventoryItemDto> setItemAmount(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name,
        @NotNull @Body Integer amount
    );

    /**
     * Equips an item to a specific slot in the inventory
     *
     * @param id        The inventory UUID
     * @param name      The item name to equip
     * @param slotIndex The equipment slot index
     * @return {@link RequestResult} containing the updated slot data
     */
    @Post("/{id}/items/{name}/equip")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventorySlotDto.class)))
    RequestResult<InventorySlotDto> equip(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name,
        @NotNull @Body Integer slotIndex
    );

    /**
     * Unequips an item from the inventory
     *
     * @param id   The inventory UUID
     * @param name The item name to unequip
     * @return {@link RequestResult} containing the updated slot data
     */
    @Post("/{id}/items/{name}/unequip")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventorySlotDto.class)))
    RequestResult<InventorySlotDto> unequipItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name
    );
}