package net.skydiverlabs.beater.match.domain.queue;

import net.skydiverlabs.beater.domain.Identifiable;
import net.skydiverlabs.beater.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Date;

/**
 * @author Nico_ND1
 */
public interface QueueEntry extends Identifiable {
    @NotNull Player getPlayer();

    @NotNull Role getRole();

    @NotNull Date getTimeJoined();

    enum Role {
        SOLO,
        TEAM,
        ANY
    }
}
