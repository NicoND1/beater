package net.skydiverlabs.beater.match.domain;

import net.skydiverlabs.beater.domain.Identifiable;
import net.skydiverlabs.beater.mirror.domain.MirrorConnection;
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

    @Nullable Date getTimeStarted();

    @Nullable Date getTimeUpdated();

    @Nullable MatchConclusion getConclusion();

    @NotNull MirrorConnection getMirrorConnection();
}
