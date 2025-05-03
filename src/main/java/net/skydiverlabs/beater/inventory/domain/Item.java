package net.skydiverlabs.beater.inventory.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

public interface Item extends Identifiable {
    @NotNull String getUnityName();

    @NotNull String getDescription();

    int getPrice();

    int getWeight();

    @NotNull Collection<ItemStat> getStats();
}
