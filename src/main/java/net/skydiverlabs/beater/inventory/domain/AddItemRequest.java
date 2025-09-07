package net.skydiverlabs.beater.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Request object for adding new items to the system. Contains all necessary information to create a new item. Including
 * name, description, and associated stats.
 */
@AllArgsConstructor
@Serdeable
public class AddItemRequest {
    private String name;
    private String description;
    private List<ItemStatDto> stats;

    /**
     * Default constructor for serialization purposes
     */
    @ApiStatus.Internal
    public AddItemRequest() {
    }

    /**
     * Gets the name of the item to be created
     *
     * @return The item name
     */
    public @NotNull String getName() {
        return this.name;
    }

    /**
     * Gets the description of the item to be created
     *
     * @return The item description
     */

    public @NotNull String getDescription() {
        return this.description;
    }

    /**
     * Gets the list of stats for the item to be created
     *
     * @return List of item statistics
     */

    public @NotNull List<ItemStatDto> getStats() {
        return this.stats;
    }

    /**
     * Sets the name of the item to be created
     *
     * @param name The item name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the description of the item to be created
     *
     * @param description The item description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Sets the list of stats for the item to be created
     *
     * @param stats List of item statistics
     */
    public void setStats(List<ItemStatDto> stats) {
        this.stats = stats;
    }
}
