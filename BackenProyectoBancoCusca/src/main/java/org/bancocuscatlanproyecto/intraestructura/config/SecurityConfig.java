package org.bancocuscatlanproyecto.intraestructura.config;

import org.bancocuscatlanproyecto.intraestructura.jwt.JWTAuthorizationFilter;
import org.bancocuscatlanproyecto.intraestructura.validation.CustomAuthEntryPoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final JWTAuthorizationFilter jwtAuthorizationFilter;
    private final CustomAuthEntryPoint customAuthEntryPoint;

    public SecurityConfig(JWTAuthorizationFilter jwtAuthorizationFilter, CustomAuthEntryPoint customAuthEntryPoint) {
        this.jwtAuthorizationFilter = jwtAuthorizationFilter;
        this.customAuthEntryPoint = customAuthEntryPoint;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(csrf->csrf.disable()).exceptionHandling(ex -> ex.authenticationEntryPoint(customAuthEntryPoint))

                .authorizeHttpRequests(
                aut ->
                        aut.requestMatchers("/api/v1/admin/categorias/**").hasRole("ADMIN")
                                .requestMatchers("/api/v1/admin/productos/**").hasRole("ADMIN")
                                .requestMatchers("/api/v1/admin/estadorepuesto/**").hasRole("ADMIN")
                                .requestMatchers("/api/v1/users/**").hasRole("ADMIN")
                                .requestMatchers("/api/v1/inventario/**").hasRole("ADMIN")
                                .requestMatchers("/api/v1/ordenes/**").hasRole("USER")
                                .requestMatchers("/api/v1/home/**").permitAll()
                                .requestMatchers("/api/v1/security/**").permitAll().anyRequest().authenticated()

        ).addFilterAfter(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class);
        return httpSecurity.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
