package net.skydiverlabs.beater.inventory.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Data Transfer Object for inventory slots
 * Handles serialization and transfer of equipment slot information
 */
@AllArgsConstructor
@Serdeable
public class InventorySlotDto implements InventorySlot {
    private UUID id;
    private int index;
    private UUID itemId;

    /**
     * Default constructor for subclassing and injection.
     */
    @SuppressWarnings("unused")
    public InventorySlotDto() {}

    /**
     * Creates an InventorySlotDto from an InventorySlot, allowing null input
     * @param slot The source slot can be null
     * @return New InventorySlotDto or null if input was null
     */
    public static @Nullable InventorySlotDto ofNullable(@Nullable InventorySlot slot) {
        if (slot == null) {
            return null;
        }

        return new InventorySlotDto(
            slot.getId(),
            slot.getIndex(),
            slot.getItemId()
        );
    }

    /**
     * Creates an InventorySlotDto from a non-null InventorySlot
     * @param slot The source slot must not be null
     * @return New InventorySlotDto instance
     * @throws NullPointerException if slot is null
     */
    public static @NotNull InventorySlotDto of(@NotNull InventorySlot slot) {
        Preconditions.checkNotNull(slot);
        return ofNullable(slot);
    }

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public int getIndex() {
        return this.index;
    }

    @Override
    public @Nullable UUID getItemId() {
        return this.itemId;
    }
}
