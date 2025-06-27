package net.skydiverlabs.beater.match.domain.queue;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Queue", description = "Queue (DTO)")
@Serdeable
public class QueueDto implements Queue {
    private UUID id;
    private List<QueueEntryDto> entries;

    public static @Nullable QueueDto ofNullable(@Nullable Queue queue) {
        if (queue == null) {
            return null;
        }

        return new QueueDto(
            queue.getId(),
            queue.getEntries().stream().map(QueueEntryDto::ofNullable).toList()
        );
    }

    public static @NotNull QueueDto of(@NotNull Queue queue) {
        Preconditions.checkNotNull(queue);
        return ofNullable(queue);
    }

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull List<QueueEntry> getEntries() {
        return this.entries.stream().map(QueueEntry.class::cast).toList();
    }
}
