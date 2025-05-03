package net.skydiverlabs.beater.inventory.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

public interface ItemStat extends Identifiable {
    @NotNull String getName();

    @NotNull String getValue();
}
