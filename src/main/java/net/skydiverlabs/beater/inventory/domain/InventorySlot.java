package net.skydiverlabs.beater.inventory.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface InventorySlot extends Identifiable {
    int getIndex();

    @Nullable UUID getItemId();
}
