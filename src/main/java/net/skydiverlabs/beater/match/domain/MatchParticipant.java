package net.skydiverlabs.beater.match.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import net.skydiverlabs.beater.player.domain.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * @author Nico_ND1
 */
public interface MatchParticipant extends Identifiable {
    @NotNull Player getPlayer();

    @Nullable String getTeam();
}
