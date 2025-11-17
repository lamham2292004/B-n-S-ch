package com.app.bansach.config;

import com.app.bansach.service.JwtAuthenticationFilter;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CorsConfigurationSource corsConfigurationSource;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // CORS
                .cors(cors -> cors.configurationSource(corsConfigurationSource))

                // CSRF
                .csrf(csrf -> csrf.disable())

                // Authorization rules
                .authorizeHttpRequests(auth -> auth
                        // Public endpoints
                        .requestMatchers("/api/health/**").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()

                        // Thể loại - Public GET, Admin for CUD
                        .requestMatchers(HttpMethod.GET, "/api/theloai/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/theloai/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/theloai/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/theloai/**").hasRole("ADMIN")

                        // Sản phẩm - Public GET, Admin for CUD
                        .requestMatchers(HttpMethod.GET, "/api/sanpham/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/sanpham/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/sanpham/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/sanpham/**").hasRole("ADMIN")

                        // Người dùng - Only Admin
                        .requestMatchers("/api/nguoidung/**").hasRole("ADMIN")

                        // Static files
                        .requestMatchers("/uploads/**").permitAll()

                        // All other requests need authentication
                        .anyRequest().authenticated()
                )

                // Session management
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Exception handling
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType("application/json;charset=UTF-8");
                            response.getWriter().write(
                                    "{\"code\": 401, \"message\": \"Vui lòng đăng nhập để tiếp tục\"}"
                            );
                        })
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            response.setContentType("application/json;charset=UTF-8");
                            response.getWriter().write(
                                    "{\"code\": 403, \"message\": \"Bạn không có quyền truy cập tài nguyên này\"}"
                            );
                        })
                )

                // Add JWT filter
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
