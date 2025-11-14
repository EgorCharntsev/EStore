package ru.kpfu.itis.charntsev.semwork.security.utils;

import jakarta.servlet.http.HttpServletRequest;

public interface AuthorizationTokenUtil {
    boolean hasAuthorizationTokenInHeaders(HttpServletRequest request);
    boolean hasAuthorizationTokenInCookies(HttpServletRequest request);

    String getTokenFromHeader(HttpServletRequest request);
    String getTokenFromCookie(HttpServletRequest request);
}
