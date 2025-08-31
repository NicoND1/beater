package net.skydiverlabs.beater.match.domain;

import io.micronaut.http.HttpStatus;
import net.skydiverlabs.beater.domain.request.exception.RequestException;

/**
 * @author Nico_ND1
 */
public class MatchMirrorNotAvailableException extends RequestException {
    public MatchMirrorNotAvailableException() {
        super(HttpStatus.SERVICE_UNAVAILABLE);
    }
}
