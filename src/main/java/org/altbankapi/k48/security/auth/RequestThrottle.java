package org.altbankapi.k48.security.auth;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.security.config.SecurityProperties;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.util.HashMap;
import java.util.Map;

/**
 * Per-address limit on login and refresh (per instance). Behind a reverse proxy set
 * server.forward-headers-strategy, or every user shares the proxy's address.
 */
@Component
@RequiredArgsConstructor
public class RequestThrottle {

    private final SecurityProperties properties;
    private final Clock clock;
    private final Map<String, Integer> counts = new HashMap<>();
    private long minute = -1;

    public synchronized void check(String clientIp) {
        long current = clock.instant().getEpochSecond() / 60;
        if (current != minute) {
            counts.clear();
            minute = current;
        }
        if (counts.merge(clientIp, 1, Integer::sum) > properties.lockout().requestsPerMinutePerIp()) {
            throw new AuthExceptions.TooManyRequests();
        }
    }
}
