package net.skydiverlabs.beater.match.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.skydiverlabs.beater.mirror.domain.MirrorConnection;
import net.skydiverlabs.beater.mirror.domain.MirrorConnectionDto;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Match", description = "Match (DTO)")
@Serdeable
public class MatchDto implements Match {
    private UUID id;
    private List<MatchParticipantDto> participants;
    private Date timeCreated;
    private Date timeStarted;
    private Date timeUpdated;
    private MatchConclusionDto conclusion;
    private MirrorConnectionDto mirrorConnection;

    public static @Nullable MatchDto ofNullable(@Nullable Match match) {
        if (match == null) {
            return null;
        }

        return new MatchDto(
            match.getId(),
            match.getParticipants().stream().map(MatchParticipantDto::of).toList(),
            match.getTimeCreated(),
            match.getTimeStarted(),
            match.getTimeUpdated(),
            MatchConclusionDto.ofNullable(match.getConclusion()),
            MirrorConnectionDto.of(match.getMirrorConnection())
        );
    }

    public static @NotNull MatchDto of(@NotNull Match match) {
        Preconditions.checkNotNull(match);
        return ofNullable(match);
    }

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull List<MatchParticipant> getParticipants() {
        return this.participants.stream().map(MatchParticipant.class::cast).toList();
    }

    @Override
    public @NotNull Date getTimeCreated() {
        return this.timeCreated;
    }

    @Override
    public @Nullable Date getTimeStarted() {
        return this.timeStarted;
    }

    @Override
    public @Nullable Date getTimeUpdated() {
        return this.timeUpdated;
    }

    @Override
    public @Nullable MatchConclusion getConclusion() {
        return this.conclusion;
    }

    @Override
    public @NotNull MirrorConnection getMirrorConnection() {
        return this.mirrorConnection;
    }
}
