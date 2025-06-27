package net.skydiverlabs.beater.match.controller;

import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Header;
import io.micronaut.http.annotation.QueryValue;
import io.micronaut.http.sse.Event;
import io.micronaut.security.authentication.Authentication;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Publisher;

/**
 * @author Nico_ND1
 */
// TODO: party queue
public interface QueueControllerV1 {
    @Get(uri = "/join", produces = MediaType.TEXT_EVENT_STREAM)
    Publisher<Event<?>> join(
        @Nullable @Header("Last-Event-ID") String lastID,
        @QueryValue String queueType,
        Authentication authentication
    );
}
