package ru.kpfu.itis.charntsev.semwork.security.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.AuthenticationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import ru.kpfu.itis.charntsev.semwork.security.details.UserDetailsServiceImpl;
import ru.kpfu.itis.charntsev.semwork.security.filters.JwtAuthenticationFilter;
import ru.kpfu.itis.charntsev.semwork.security.filters.JwtAuthorizationFilter;
import ru.kpfu.itis.charntsev.semwork.security.utils.AuthorizationTokenUtil;
import ru.kpfu.itis.charntsev.semwork.security.utils.JwtUtil;

@EnableWebSecurity
@RequiredArgsConstructor
@Configuration
public class SecurityConfig {

    private final UserDetailsServiceImpl userDetailsServiceImpl;

    private final AuthenticationProvider provider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity security, JwtUtil jwtUtil,
                                                   ObjectMapper objectMapper,
                                                   AuthorizationTokenUtil authorizationHeaderUtil) throws Exception {
        JwtAuthenticationFilter jwtAuthenticationFilter = new JwtAuthenticationFilter(
                security.getSharedObject(AuthenticationManager.class),
                jwtUtil,
                objectMapper,
                authorizationHeaderUtil
        );

        JwtAuthorizationFilter jwtAuthorizationFilter = new JwtAuthorizationFilter(authorizationHeaderUtil, jwtUtil);

        security.csrf(AbstractHttpConfigurer::disable);

        security.authorizeHttpRequests(auth -> {
            auth.requestMatchers("/pages/sign_in").permitAll()
                    .requestMatchers("/pages/css").permitAll()
                    .requestMatchers("/pages/css/**").permitAll()
                    .requestMatchers("/pages/sign_up").permitAll()
                    .requestMatchers("/pages/home").permitAll()
                    .requestMatchers("/pages/sign_up").permitAll()
                    .requestMatchers("/pages/profile").authenticated()
                    .requestMatchers("/pages/advertisements").authenticated()
                    .requestMatchers("/pages/create_advertisement").authenticated()
                    .requestMatchers("/pages/edit_profile").authenticated()
                    .requestMatchers("/pages/advertisement_info").permitAll()
                    .requestMatchers("/admins/").hasAuthority("ADMIN")
                    .requestMatchers("/control/admin").hasAuthority("ADMIN")
                    .requestMatchers("/coaches/").hasAuthority("ADMIN")
                    .requestMatchers("/error").permitAll();
        }).formLogin(formLogin -> {
            formLogin.loginPage("/pages/sign_in")
                    .loginProcessingUrl("/pages/home")
                    .successForwardUrl("/pages/profile");
        }).logout(logout -> {
            logout.logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET"))
                    .logoutSuccessUrl("/")
                    .invalidateHttpSession(true)
                    .deleteCookies("JSESSIONID");
        });


        security.addFilter(jwtAuthenticationFilter);
        security.addFilterBefore(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class);

        return security.build();
    }

    @Autowired
    public void bindUserDetailsServiceAndPasswordEncoder(AuthenticationManagerBuilder builder, PasswordEncoder passwordEncoder) throws Exception {
        builder.userDetailsService(userDetailsServiceImpl).passwordEncoder(passwordEncoder);
        builder.authenticationProvider(provider);
    }
}
