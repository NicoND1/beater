package net.skydiverlabs.beater.inventory.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

/**
 * Represents an item instance within an inventory
 * Contains the item definition and its current stack size
 */
public interface InventoryItem extends Identifiable {
    /**
     * Gets the item definition for this inventory item
     * @return The base item definition
     */
    @NotNull Item getItem();

    /**
     * Gets the current stack size of this item
     * @return The number of items in this stack
     */
    int getAmount();
}