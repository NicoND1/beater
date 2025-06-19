package net.skydiverlabs.beater.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Data Transfer Object for inventory items
 * Represents an item instance within an inventory with its quantity
 * Used for serialization and network transfer of inventory item data
 */
@AllArgsConstructor
@Serdeable
public class InventoryItemDto implements InventoryItem {
    private UUID id;
    private ItemDto item;
    private int amount;

    /**
     * Default constructor for subclassing and injection.
     */
    @SuppressWarnings("unused")
    public InventoryItemDto() {}

    /**
     * Creates an InventoryItemDto from an InventoryItem, allowing null input
     * @param item The source inventory item can be null
     * @return New InventoryItemDto or null if input was null
     */
    public static @Nullable InventoryItemDto ofNullable(@Nullable InventoryItem item) {
        if (item == null) {
            return null;
        }

        return new InventoryItemDto(
            item.getId(),
            ItemDto.of(item.getItem()),
            item.getAmount()
        );
    }

    /**
     * Creates an InventoryItemDto from a non-null InventoryItem
     * @param item The source inventory item must not be null
     * @return New InventoryItemDto instance
     */
    public static @NotNull InventoryItemDto of(@NotNull InventoryItem item) {
        return ofNullable(item);
    }

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull ItemDto getItem() {
        return this.item;
    }

    @Override
    public int getAmount() {
        return this.amount;
    }
}
