package org.altbankapi.k48.security.auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * Security events, on the logger "SECURITY_AUDIT" (send it to its own file). Never logs passwords or
 * tokens. The correlation id of each line comes from your CorrelationIdFilter.
 */
@Component
public class SecurityAudit {

    private static final Logger LOG = LoggerFactory.getLogger("SECURITY_AUDIT");
    private static final Pattern USER_CODE = Pattern.compile("[A-Z0-9_.-]{1,5}");

    public void record(String event, String userCode, String clientIp) {
        // A user code is typed by the caller: anything odd is not written to the log.
        String user = userCode != null && USER_CODE.matcher(userCode).matches() ? userCode : "?";
        LOG.info("event={} user={} ip={}", event, user, clientIp);
    }
}
