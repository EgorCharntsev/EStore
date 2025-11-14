package ru.kpfu.itis.charntsev.semwork.security.filters;

import com.auth0.jwt.exceptions.JWTVerificationException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import ru.kpfu.itis.charntsev.semwork.security.utils.AuthorizationTokenUtil;
import ru.kpfu.itis.charntsev.semwork.security.utils.JwtUtil;

import java.io.IOException;
import static ru.kpfu.itis.charntsev.semwork.security.filters.JwtAuthenticationFilter.AUTHENTICATION_URL;

@RequiredArgsConstructor
public class JwtAuthorizationFilter extends OncePerRequestFilter {
    private final AuthorizationTokenUtil authorizationHeaderUtil;

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        if(request.getServletPath().equals(AUTHENTICATION_URL)) {
            filterChain.doFilter(request, response);
            return;
        }

        if(authorizationHeaderUtil.hasAuthorizationTokenInHeaders(request)) {
            String jwt = authorizationHeaderUtil.getTokenFromHeader(request);

            handleJwt(request, response, filterChain, jwt);

        } else if (session.getAttribute("auth") != null) {
            Authentication authentication = (Authentication) session.getAttribute("auth");
            SecurityContextHolder.getContext().setAuthentication(authentication);

            filterChain.doFilter(request, response);
        } else {
            filterChain.doFilter(request, response);
        }

    }

    private void handleJwt(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain, String jwt) throws IOException, ServletException {
        try {
            Authentication authentication = jwtUtil.buildAuthentication(jwt);

            SecurityContextHolder.getContext().setAuthentication(authentication);

            filterChain.doFilter(request, response);
        } catch (JWTVerificationException e) {
            logger.info(e.getMessage());
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }
}
