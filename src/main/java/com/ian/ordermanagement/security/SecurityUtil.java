package com.ian.ordermanagement.security;

import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

    public static String getLoggedUserEmail() {
        return (String) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();
    }
}