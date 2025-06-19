package net.skydiverlabs.beater.match.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Date;
import java.util.List;

/**
 * @author Nico_ND1
 */
public interface Match extends Identifiable {
    @NotNull List<MatchParticipant> getParticipants();

    @NotNull Date getTimeCreated();

    @NotNull Date getTimeStarted();

    @NotNull Date getTimeUpdated();

    @Nullable MatchConclusion getConclusion();
}
