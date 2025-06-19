package net.skydiverlabs.beater.match.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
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
@Schema(name = "Match Conclusion", description = "Match Conclusion (DTO)")
@Serdeable
public class MatchConclusionDto implements MatchConclusion {
    private UUID id;
    private Date time;
    private Status status;
    private String context;
    private List<MatchParticipantDto> winners;

    public static @Nullable MatchConclusionDto ofNullable(@Nullable MatchConclusion matchConclusion) {
        if (matchConclusion == null) {
            return null;
        }

        return new MatchConclusionDto(
            matchConclusion.getId(),
            matchConclusion.getTime(),
            matchConclusion.getStatus(),
            matchConclusion.getContext(),
            matchConclusion.getWinners() == null ? List.of()
                : matchConclusion.getWinners().stream().map(MatchParticipantDto::of).toList()
        );
    }

    public static @NotNull MatchConclusionDto of(@NotNull MatchConclusion matchConclusion) {
        Preconditions.checkNotNull(matchConclusion);
        return ofNullable(matchConclusion);
    }

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull Date getTime() {
        return this.time;
    }

    @Override
    public @NotNull Status getStatus() {
        return this.status;
    }

    @Override
    public @Nullable String getContext() {
        return this.context;
    }

    @Override
    public @Nullable List<MatchParticipant> getWinners() {
        return this.winners.stream().map(MatchParticipant.class::cast).toList();
    }
}
