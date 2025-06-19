package net.skydiverlabs.beater.inventory.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Represents a game item definition
 * Contains base information about items such as name, description and stats
 */
public interface Item extends Identifiable {

    /**
     * Gets the internal Unity engine name for this item
     * @return The Unity-specific identifier for this item
     */
    @NotNull String getUnityName();

    /**
     * Gets the display name of the item
     * @return The human-readable name of the item
     */
    @NotNull String getName();

    /**
     * Gets the item's description text
     * @return The detailed description of the item
     */
    @NotNull String getDescription();

    /**
     * Gets the collection of stats associated with this item
     * @return Collection of item statistics and attributes
     */
    @NotNull Collection<ItemStat> getStats();
}
