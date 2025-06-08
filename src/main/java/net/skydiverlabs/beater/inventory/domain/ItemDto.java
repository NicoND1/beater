package net.skydiverlabs.beater.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * Data Transfer Object for item information
 * Handles serialization and transfer of item data between system components
 */
@AllArgsConstructor
@Serdeable
public class ItemDto implements Item {
    private UUID id;
    private String unityName;
    private String name;
    private String description;
    private List<ItemStatDto> stats;

    /**
     * Default constructor for subclassing and injection.
     */
    @SuppressWarnings("unused")
    public ItemDto() {}

    /**
     * Creates an ItemDto from an Item, allowing null input
     * @param item The source item can be null
     * @return New ItemDto or null if input was null
     */
    public static @Nullable ItemDto ofNullable(@Nullable Item item) {
        if (item == null) {
            return null;
        }

        return new ItemDto(
            item.getId(),
            item.getUnityName(),
            item.getName(),
            item.getDescription(),
            item.getStats().stream().map(ItemStatDto::of).toList()
        );
    }

    /**
     * Creates an ItemDto from a non-null Item
     * @param item The source item must not be null
     * @return New ItemDto instance
     */
    public static @NotNull ItemDto of(@NotNull Item item) {
        return ofNullable(item);
    }

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull String getUnityName() {
        return this.unityName;
    }

    @Override
    public @NotNull String getName() {
        return this.name;
    }

    @Override
    public @NotNull String getDescription() {
        return this.description;
    }


    @Override
    public @NotNull Collection<ItemStat> getStats() {
        return this.stats.stream()
            .map(ItemStat.class::cast)
            .toList();
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setUnityName(String unityName) {
        this.unityName = unityName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStats(List<ItemStatDto> stats) {
        this.stats = stats;
    }
}
