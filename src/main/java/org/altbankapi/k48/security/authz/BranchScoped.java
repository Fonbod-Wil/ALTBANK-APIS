package org.altbankapi.k48.security.authz;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Names the path variable or query parameter holding the branch code. Put it on an endpoint ONLY if
 * that value really filters the data returned or changed.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface BranchScoped {
    String value();
}
