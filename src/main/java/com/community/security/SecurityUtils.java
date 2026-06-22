package com.community.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class SecurityUtils {

    private SecurityUtils() {}

    public static CommunityUserDetails currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof CommunityUserDetails u)) {
            throw new IllegalStateException("未登录");
        }
        return u;
    }

    public static Long currentUserId() {
        return currentUser().getId();
    }
}
