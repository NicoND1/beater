package net.skydiverlabs.beater.inventory.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

/**
 * Represents a statistic or attribute for an item
 * Defines properties that affect item behavior or characteristics
 * Examples include damage, durability, weight, etc.
 */
public interface ItemStat extends Identifiable {

    /**
     * Gets the name of this statistic
     * @return The identifier name of the stat
     */
    @NotNull String getName();

    /**
     * Gets the value of this statistic
     * @return The current value of the stat
     */
    @NotNull String getValue();
}
