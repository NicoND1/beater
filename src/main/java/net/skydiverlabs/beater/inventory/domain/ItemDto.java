package net.skydiverlabs.beater.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Serdeable
public class ItemDto implements Item {
    private UUID id;
    private String unityName;
    private String name;
    private String description;
    private List<ItemStatDto> stats;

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
}
