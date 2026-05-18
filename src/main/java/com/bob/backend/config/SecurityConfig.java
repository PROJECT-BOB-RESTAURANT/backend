package com.bob.backend.config;

import com.bob.backend.entity.UserEntity;
import com.bob.backend.exception.api.ApiError;
import com.bob.backend.exception.api.ApiErrorEnvelope;
import com.bob.backend.repository.UserRepository;
import com.bob.backend.security.JwtAuthenticationFilter;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import java.io.IOException;
import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return objectMapper;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository) {
        return username -> {
            UserEntity user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

            return User.withUsername(user.getUsername())
                    .password(user.getPassword())
                    .roles(user.getRole().name()) // must be ADMIN / MANAGER / STAFF
                    .build();
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            ObjectMapper objectMapper,
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) throws Exception {

        http
                // ❗ FIXED: proper CORS for frontend + localhost
                .cors(cors -> cors.configurationSource(request -> {
                    CorsConfiguration config = new CorsConfiguration();

                    // Allow local dev + the actual Vercel production domain + Vercel preview deployments.
                    // NOTE: Because allowCredentials(true) is enabled, we must NOT use "*".
                    config.setAllowedOriginPatterns(List.of(
                            "http://localhost:5173",
                            "https://frontend-six-cyan-82.vercel.app",
                            "https://*.vercel.app"
                    ));

                    config.setAllowedMethods(List.of(
                            "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"
                    ));

                    config.setAllowedHeaders(List.of("*"));
                    config.setAllowCredentials(true);
                    // Cache preflight in the browser (seconds)
                    config.setMaxAge(3600L);

                    return config;
                }))

                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) ->
                                writeError(response, objectMapper,
                                        HttpStatus.UNAUTHORIZED,
                                        "UNAUTHORIZED",
                                        "Authentication is required"
                                )
                        )
                        .accessDeniedHandler((request, response, accessDeniedException) ->
                                writeError(response, objectMapper,
                                        HttpStatus.FORBIDDEN,
                                        "FORBIDDEN",
                                        "You do not have permission to access this resource"
                                )
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // public endpoints
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/auth/register").permitAll()

                        // admin/user management
                        .requestMatchers(HttpMethod.GET, "/api/v1/auth/users/**")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers(HttpMethod.PATCH, "/api/v1/auth/users/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/v1/auth/users/**")
                        .hasRole("ADMIN")

                        // staff operations
                        .requestMatchers(HttpMethod.POST,
                                "/api/v1/restaurants/*/reservations/**",
                                "/api/v1/restaurants/*/tables/**"
                        ).hasAnyRole("ADMIN", "MANAGER", "STAFF")

                        .requestMatchers(HttpMethod.PATCH,
                                "/api/v1/restaurants/*/reservations/**",
                                "/api/v1/restaurants/*/tables/**"
                        ).hasAnyRole("ADMIN", "MANAGER", "STAFF")

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/v1/restaurants/*/reservations/**",
                                "/api/v1/restaurants/*/tables/**"
                        ).hasAnyRole("ADMIN", "MANAGER", "STAFF")

                        // general API rules
                        .requestMatchers(HttpMethod.GET, "/api/v1/**")
                        .hasAnyRole("ADMIN", "MANAGER", "STAFF")

                        .requestMatchers(HttpMethod.POST, "/api/v1/**")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers(HttpMethod.PUT, "/api/v1/**")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers(HttpMethod.PATCH, "/api/v1/**")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers(HttpMethod.DELETE, "/api/v1/**")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    private void writeError(
            HttpServletResponse response,
            ObjectMapper objectMapper,
            HttpStatus status,
            String code,
            String message
    ) throws IOException {

        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        ApiErrorEnvelope envelope =
                ApiErrorEnvelope.of(code, message, List.<ApiError.Detail>of());

        objectMapper.writeValue(response.getOutputStream(), envelope);
    }
}