
package com.virasat.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    // Store authenticated user information in an HTTP session.
    @Bean
    public SecurityContextRepository securityContextRepository() {
        return new HttpSessionSecurityContextRepository();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            SecurityContextRepository securityContextRepository)
            throws Exception {

        http
            // Temporary development setting.
            .csrf(csrf -> csrf.disable())
            .exceptionHandling(exception -> exception
    .authenticationEntryPoint(
        new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
    )
)

            // Load and save authentication using HTTP sessions.
            .securityContext(context -> context
                .securityContextRepository(securityContextRepository)
            )

            .authorizeHttpRequests(auth -> auth

                // Public registration and login.
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/auth/register",
                    "/api/auth/login"
                ).permitAll()

                // These endpoints require an authenticated user.
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/auth/me"
                ).authenticated()

                .requestMatchers(
                    HttpMethod.POST,
                    "/api/auth/logout"
                ).authenticated()

                // Only administrators can access admin APIs.
                .requestMatchers("/api/admin/**")
                .hasRole("ADMIN")

                // Public visitors can browse using GET requests.
                .requestMatchers(HttpMethod.GET, "/api/**")
                .permitAll()

                // Other API operations require authentication.
                .requestMatchers("/api/**")
                .authenticated()

                .anyRequest()
                .authenticated()
            );

        return http.build();
    }

    @Bean
    public org.springframework.security.authentication.AuthenticationManager
            authenticationManager(
                org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration configuration)
                throws Exception {

        return configuration.getAuthenticationManager();
    }
}
