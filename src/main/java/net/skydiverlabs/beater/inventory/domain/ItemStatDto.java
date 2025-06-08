package net.skydiverlabs.beater.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Data Transfer Object for item statistics
 * Handles serialization and transfer of item stat information
 * Used for network communication and storage operations
 */
@AllArgsConstructor
@Serdeable
public class ItemStatDto implements ItemStat {
    private UUID id;
    private String name;
    private String value;

    /**
     * Default constructor for subclassing and injection.
     */
    @SuppressWarnings("unused")
    public ItemStatDto() {}

    /**
     * Creates an ItemStatDto from an ItemStat, allowing null input
     * @param itemStat The source item stat can be null
     * @return New ItemStatDto or null if input was null
     */
    public static @Nullable ItemStatDto ofNullable(@Nullable ItemStat itemStat) {
        if (itemStat == null) {
            return null;
        }

        return new ItemStatDto(
            itemStat.getId(),
            itemStat.getName(),
            itemStat.getValue()
        );
    }

    /**
     * Creates an ItemStatDto from a non-null ItemStat
     * @param itemStat The source item stat must not be null
     * @return New ItemStatDto instance
     */
    public static @NotNull ItemStatDto of(@NotNull ItemStat itemStat) {
        return ofNullable(itemStat);
    }

    /**
     * Gets the unique identifier of this stat
     * @return The UUID of the stat
     */
    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    /**
     * Gets the name of this stat
     * @return The identifier name of the stat
     */
    @Override
    public @NotNull String getName() {
        return this.name;
    }

    /**
     * Gets the value of this stat
     * @return The current value of the stat
     */
    @Override
    public @NotNull String getValue() {
        return this.value;
    }


    /**
     * Sets the name of this stat
     * @param id  The identifier name of the stat
     */
    public void setId(UUID id) {
        this.id = id;
    }

    /**
     * Sets the name of this stat
     * @param name  The identifier name of the stat
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the value of this stat
     * @param value  The current value of the stat
     */
    public void setValue(String value) {
        this.value = value;
    }
}
