package net.skydiverlabs.beater.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.UUID;

/**
 * Data Transfer Object for inventory management. Contains collections of items and equipment slots. Used for network
 * transmission and storage operations.
 */
@AllArgsConstructor
@Serdeable
public class InventoryDto implements Inventory {
    private UUID id;
    private Collection<InventoryItemDto> items;
    private Collection<InventorySlotDto> slots;

    /**
     * No-argument constructor for serialization frameworks
     */
    @ApiStatus.Internal
    public InventoryDto() {
    }

    /**
     * Gets the unique identifier of this inventory
     *
     * @return The UUID of the inventory
     */
    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    /**
     * Gets all items in this inventory
     *
     * @return Collection of inventory items
     */
    @Override
    public @NotNull Collection<InventoryItem> getItems() {
        return this.items.stream()
            .map(InventoryItem.class::cast)
            .toList();
    }

    /**
     * Gets all equipment slots in this inventory
     *
     * @return Collection of inventory slots
     */
    @Override
    public @NotNull Collection<InventorySlot> getSlots() {
        return this.slots.stream()
            .map(InventorySlot.class::cast)
            .toList();
    }

    /**
     * Creates an InventoryDto from an Inventory, allowing null input
     *
     * @param inventory The source inventory can be null
     * @return New InventoryDto or null if input was null
     */
    public static @Nullable InventoryDto ofNullable(@Nullable Inventory inventory) {
        if (inventory == null) {
            return null;
        }

        return new InventoryDto(
            inventory.getId(),
            inventory.getItems().stream()
                .map(InventoryItemDto::of)
                .toList(),
            inventory.getSlots().stream()
                .map(InventorySlotDto::of)
                .toList()
        );
    }

    /**
     * Creates an InventoryDto from a non-null Inventory
     *
     * @param inventory The source inventory must not be null
     * @return New InventoryDto instance
     * @throws NullPointerException if inventory is null
     */
    public static @NotNull InventoryDto of(@NotNull Inventory inventory) {
        return ofNullable(inventory);
    }
}
