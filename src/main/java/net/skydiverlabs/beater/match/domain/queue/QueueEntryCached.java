package net.skydiverlabs.beater.match.domain.queue;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Serdeable
public final class QueueEntryCached {
    private Date timeJoined;
    private QueueEntry.Role role;
}
