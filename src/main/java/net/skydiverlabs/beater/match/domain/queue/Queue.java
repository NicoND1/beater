package net.skydiverlabs.beater.match.domain.queue;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * @author Nico_ND1
 */
public interface Queue extends Identifiable {
    @NotNull List<QueueEntry> getEntries();
}
