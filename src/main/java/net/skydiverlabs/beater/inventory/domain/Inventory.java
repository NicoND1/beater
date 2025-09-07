package net.skydiverlabs.beater.inventory.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Represents a container for items in the game. Manages collections of items and equipment slots.
 */
public interface Inventory extends Identifiable {
    /**
     * Retrieves all items stored in this inventory
     *
     * @return Collection of inventory items
     */
    @NotNull Collection<InventoryItem> getItems();

    /**
     * Retrieves all equipment slots in this inventory
     *
     * @return Collection of inventory slots
     */
    @NotNull Collection<InventorySlot> getSlots();
}