package net.skydiverlabs.beater.domain;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Base interface for all entities that require unique identification. Provides a consistent way to identify and track
 * entities using a {@link UUID}. Used across the system for entity management and relationships.
 */
public interface Identifiable {
    /**
     * Retrieves the unique identifier for this entity
     *
     * @return The UUID of the entity
     */
    @NotNull UUID getId();
}
