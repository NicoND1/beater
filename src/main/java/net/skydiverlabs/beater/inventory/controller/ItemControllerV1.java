package net.skydiverlabs.beater.inventory.controller;

import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Part;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.multipart.CompletedFileUpload;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.inventory.domain.AddItemRequest;
import net.skydiverlabs.beater.inventory.domain.ItemDto;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * REST controller interface for item management Provides endpoints for creating, retrieving, and managing game items
 */
@SuppressWarnings("unused")
public interface ItemControllerV1 {
    /**
     * GET: Returns all Items
     *
     * @return HTTP response indicating success or failure
     */
    @Get
    RequestResult<List<ItemDto>> getAllItems();

    /**
     * POST: Upload an item image
     *
     * @param unityName:   The name of the item in Unity
     * @param imageUpload: The image as a file which shall be uploaded
     * @return HTTP response indicating success or failure
     */
    @Post(value = "/{unityName}/image", consumes = "multipart/form-data")
    RequestResult<?> uploadItemImage(
        @NotNull @PathVariable String unityName,
        @Part("file") CompletedFileUpload imageUpload
    );

    /**
     * GET: Returns the image of an item
     *
     * @param unityName: The name of the item in Unity
     * @return HTTP response indicating success or failure
     */
    @Get("/{unityName}/image")
    @Produces(MediaType.IMAGE_PNG)
    byte[] getItemImage(
        @NotNull @PathVariable String unityName
    );

    /**
     * Creates a new item in the system
     *
     * @param unityName  The Unity-specific name for the new item
     * @param addRequest Request object containing item details (name, description, stats)
     * @return HTTP response containing the created item data
     */
    @Post("/{unityName}")
    RequestResult<ItemDto> addItem(
        @NotNull @PathVariable String unityName,
        @NotNull @Body AddItemRequest addRequest
    );

    /**
     * Removes an item from the system
     *
     * @param unityName The Unity-specific name of the item to delete
     * @return HTTP response indicating success or failure
     */
    @Delete("/{unityName}")
    RequestResult<ItemDto> deleteItem(@NotNull @PathVariable String unityName);
}
