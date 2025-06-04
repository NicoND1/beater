package net.skydiverlabs.beater.inventory.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Represents an equipment slot in the inventory system
 * Can hold one item at a time and has a specific position index
 */
public interface InventorySlot extends Identifiable {
    /**
     * Gets the position index of this slot in the inventory
     * @return The slot's index
     */
    int getIndex();

    /**
     * Gets the ID of the item currently in this slot
     * @return UUID of the stored item, or null if empty
     */
    @Nullable UUID getItemId();
}