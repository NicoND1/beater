package net.skydiverlabs.beater.mirror.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.skydiverlabs.beater.player.domain.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Serdeable
public class MirrorDto implements Mirror {
    private UUID id;
    private Date lastUpdate;
    private String host;
    private int port;

    @Override
    public @NotNull Collection<Player> getPlayers() {
        return List.of();
    }

    public static @Nullable MirrorDto ofNullable(@Nullable Mirror mirror) {
        if (mirror == null) {
            return null;
        }

        return new MirrorDto(
            mirror.getId(),
            mirror.getLastUpdate(),
            mirror.getHost(),
            mirror.getPort()
        );
    }

    public static @NotNull MirrorDto of(@NotNull Mirror mirror) {
        Preconditions.checkNotNull(mirror);
        return ofNullable(mirror);
    }
}
