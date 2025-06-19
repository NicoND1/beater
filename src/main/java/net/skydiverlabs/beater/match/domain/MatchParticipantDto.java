package net.skydiverlabs.beater.match.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.skydiverlabs.beater.player.domain.Player;
import net.skydiverlabs.beater.player.domain.PlayerDto;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Match Participant", description = "Match Participant (DTO)")
@Serdeable
public class MatchParticipantDto implements MatchParticipant {
    private UUID id;
    private PlayerDto player;
    private String team;

    public static @Nullable MatchParticipantDto ofNullable(@Nullable MatchParticipant matchParticipant) {
        if (matchParticipant == null) {
            return null;
        }

        return new MatchParticipantDto(
            matchParticipant.getId(),
            PlayerDto.ofNullable(matchParticipant.getPlayer()),
            matchParticipant.getTeam()
        );
    }

    public static @NotNull MatchParticipantDto of(@NotNull MatchParticipant matchParticipant) {
        Preconditions.checkNotNull(matchParticipant);
        return ofNullable(matchParticipant);
    }

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull Player getPlayer() {
        return this.player;
    }

    @Override
    public @Nullable String getTeam() {
        return this.team;
    }
}
