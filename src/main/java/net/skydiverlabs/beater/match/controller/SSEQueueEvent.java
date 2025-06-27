package net.skydiverlabs.beater.match.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SSEQueueEvent<T> {
    private String id;
    private Type type;
    private T data;

    public SSEQueueEvent(@NotNull Type type, @Nullable T data) {
        this(String.valueOf(System.currentTimeMillis()), type, data);
    }

    public enum Type {
        HEARTBEAT,
        MATCH_FOUND,
        TIME_ESTIMATE,
        CLOSE
    }
}
