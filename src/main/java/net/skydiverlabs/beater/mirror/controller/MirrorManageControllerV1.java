package net.skydiverlabs.beater.mirror.controller;

import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.QueryValue;
import net.skydiverlabs.beater.mirror.domain.MirrorListRequestResult;

/**
 * @author Nico_ND1
 */
public interface MirrorManageControllerV1 {
    @Get
    MirrorListRequestResult findAllMirrors(
        @QueryValue(defaultValue = "false") boolean includeInactive
    );
}
