package net.skydiverlabs.beater.player.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Data Transfer Object for player information
 * Handles player data serialization and transfer between system components
 * Contains essential player information like ID and name
 */
@AllArgsConstructor
@Schema(name = "Player", description = "Player (DTO)")
@Serdeable
public class PlayerDto implements Player {
    private UUID id;
    private String name;

    /**
     * Default constructor for subclassing and injection.
     */
    @SuppressWarnings("unused")
    public PlayerDto() {}

    /**
     * Creates a PlayerDto from a Player entity, allowing null input
     * @param player The source player entity can be null
     * @return New PlayerDto or null if input was null
     */
    public static @Nullable PlayerDto ofNullable(@Nullable Player player) {
        if (player == null) {
            return null;
        }

        return new PlayerDto(
            player.getId(),
            player.getName()
        );
    }

    /**
     * Creates a PlayerDto from a non-null Player entity
     * @param player The source player entity must not be null
     * @return New PlayerDto instance
     * @throws NullPointerException if the player is null
     */
    public static @NotNull PlayerDto of(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        return ofNullable(player);
    }

    @Override
    @Schema(description = "ID of the entity")
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    @Schema(description = "Name")
    public @NotNull String getName() {
        return this.name;
    }
}
