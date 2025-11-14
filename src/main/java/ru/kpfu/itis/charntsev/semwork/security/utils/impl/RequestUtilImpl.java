package ru.kpfu.itis.charntsev.semwork.security.utils.impl;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import jakarta.servlet.http.Cookie;
import ru.kpfu.itis.charntsev.semwork.security.utils.AuthorizationTokenUtil;

@Component
public class RequestUtilImpl implements AuthorizationTokenUtil {
    private static final String AUTHORIZATION_HEADER_NAME = "Authorization";

    private static final String BEARER = "Bearer ";
    private static final String AUTHORIZATION_COOKIE_NAME = "jwt";
    private static final String COOKIE_BEARER = "JWT ";

    @Override
    public boolean hasAuthorizationTokenInHeaders(HttpServletRequest request) {
        String header = request.getHeader(AUTHORIZATION_HEADER_NAME);
        return header != null && header.startsWith(BEARER);
    }

    @Override
    public boolean hasAuthorizationTokenInCookies(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        for (Cookie cookie : cookies) {
            if (cookie.getName().equals(AUTHORIZATION_COOKIE_NAME)) {
                return cookie.getValue().startsWith(COOKIE_BEARER);
            }
        }
        return false;
    }

    @Override
    public String getTokenFromHeader(HttpServletRequest request) {
        String header = request.getHeader(AUTHORIZATION_HEADER_NAME);
        return header.substring(BEARER.length());
    }

    @Override
    public String getTokenFromCookie(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        for (Cookie cookie : cookies) {
            if (cookie.getName().equals(AUTHORIZATION_COOKIE_NAME)) {
                return cookie.getValue().substring(COOKIE_BEARER.length());
            }
        }
        return null;
    }
}
