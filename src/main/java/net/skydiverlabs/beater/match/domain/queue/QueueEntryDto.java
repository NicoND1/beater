package net.skydiverlabs.beater.match.domain.queue;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.skydiverlabs.beater.player.domain.Player;
import net.skydiverlabs.beater.player.domain.PlayerDto;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Queue Entry", description = "Queue Entry (DTO)")
@Serdeable
public class QueueEntryDto implements QueueEntry {
    private UUID id;
    private PlayerDto player;
    private Role role;
    private Date timeJoined;

    public static @Nullable QueueEntryDto ofNullable(@Nullable QueueEntry queueEntry) {
        if (queueEntry == null) {
            return null;
        }

        return new QueueEntryDto(
            queueEntry.getId(),
            PlayerDto.of(queueEntry.getPlayer()),
            queueEntry.getRole(),
            queueEntry.getTimeJoined()
        );
    }

    public static @NotNull QueueEntryDto of(@NotNull QueueEntry queueEntry) {
        Preconditions.checkNotNull(queueEntry);
        return ofNullable(queueEntry);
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
    public @NotNull Role getRole() {
        return this.role;
    }

    @Override
    public @NotNull Date getTimeJoined() {
        return this.timeJoined;
    }
}
