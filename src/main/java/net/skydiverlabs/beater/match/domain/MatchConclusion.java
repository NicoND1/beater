package net.skydiverlabs.beater.match.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Date;
import java.util.List;

/**
 * @author Nico_ND1
 */
public interface MatchConclusion extends Identifiable {
    @NotNull Date getTime();

    @NotNull Status getStatus();

    @Nullable String getContext();

    @Nullable List<MatchParticipant> getWinners();

    enum Status {
        UNKNOWN,
        WIN,
        DRAW,
        ABORTED
    }
}
