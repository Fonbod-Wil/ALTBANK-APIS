package org.altbankapi.k48.security.authz;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Map;

/**
 * Deny by default: a user limited to some branches may call only {@link SharedData} handlers, or a
 * {@link BranchScoped} handler with one of those branches. A forgotten annotation gives 403, not a leak.
 */
@Component
@RequiredArgsConstructor
public class BranchInterceptor implements HandlerInterceptor {

    private final BranchGuard guard;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!(handler instanceof HandlerMethod method)
                || !(SecurityContextHolder.getContext().getAuthentication() instanceof JwtAuthenticationToken)
                || guard.hasAllBranches()
                || method.getBeanType().isAnnotationPresent(SharedData.class)
                || method.hasMethodAnnotation(SharedData.class)) {
            return true;
        }
        BranchScoped scoped = method.getMethodAnnotation(BranchScoped.class);
        if (scoped == null) {
            throw new AccessDeniedException("This operation needs head-office access");
        }
        guard.require(requestedBranch(request, scoped.value()));
        return true;
    }

    private static String requestedBranch(HttpServletRequest request, String name) {
        Object path = request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);
        if (path instanceof Map<?, ?> variables && variables.get(name) != null) {
            return variables.get(name).toString();
        }
        String[] values = request.getParameterValues(name);
        return values != null && values.length == 1 ? values[0] : null;
    }
}
