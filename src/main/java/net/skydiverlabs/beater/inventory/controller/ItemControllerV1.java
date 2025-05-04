package net.skydiverlabs.beater.inventory.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Part;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.multipart.CompletedFileUpload;
import net.skydiverlabs.beater.inventory.domain.AddItemRequest;
import net.skydiverlabs.beater.inventory.domain.ItemDto;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * @author Nico_ND1
 */
public interface ItemControllerV1 {
    @Get
    HttpResponse<List<ItemDto>> getAllItems();

    @Post(value = "/{unityName}/image", consumes = "multipart/form-data")
    HttpResponse<?> uploadItemImage(
        @NotNull @PathVariable String unityName,
        @Part("file") CompletedFileUpload imageUpload
    );

    @Get("/{unityName}/image")
    HttpResponse<byte[]> getItemImage(
        @NotNull @PathVariable String unityName
    );

    @Post("/{unityName}")
    HttpResponse<ItemDto> addItem(
        @NotNull @PathVariable String unityName,
        @NotNull @Body AddItemRequest addRequest
    );

    @Delete("/{unityName}")
    HttpResponse<ItemDto> deleteItem(@NotNull @PathVariable String unityName);
}
