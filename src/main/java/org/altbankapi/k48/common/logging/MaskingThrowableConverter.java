package org.altbankapi.k48.common.logging;

import ch.qos.logback.classic.pattern.ThrowableProxyConverter;
import ch.qos.logback.classic.spi.IThrowableProxy;

/** Stack traces need masking too: exception messages often quote the data that caused them. */
public class MaskingThrowableConverter extends ThrowableProxyConverter {

    @Override
    protected String throwableProxyToString(IThrowableProxy proxy) {
        return DataMasker.mask(super.throwableProxyToString(proxy));
    }
}
