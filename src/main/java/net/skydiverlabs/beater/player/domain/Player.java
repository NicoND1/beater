package net.skydiverlabs.beater.player.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

/**
 * Represents a player entity in the game system
 * Provides basic player information and identification
 */
public interface Player extends Identifiable {
    /**
     * Retrieves the player's display name
     * @return The unique name of the player
     */
    @NotNull String getName();
}