package com.aeropuerto.config;



import com.aeropuerto.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain filter(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, "/api/vuelos").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vuelos/*").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/aerolineas").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/aeropuertos").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/aviones").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/clases").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/tipos-ubicacion").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/aviones/*/asientos").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vuelos/*/segmentos").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vuelos/*/tarifas").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vuelos/*/mapa-asientos").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}