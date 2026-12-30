package com.nthn.tourflowbackend.security.config;

import com.nthn.tourflowbackend.security.handler.JsonAccessDeniedHandler;
import com.nthn.tourflowbackend.security.handler.JsonAuthenticationEntryPoint;
import com.nthn.tourflowbackend.security.jwt.JwtAuthenticationFilter;
import com.nthn.tourflowbackend.security.jwt.JwtProperties;
import com.nthn.tourflowbackend.security.service.impl.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
@EnableConfigurationProperties(JwtProperties.class)
@RequiredArgsConstructor
public class SecurityConfig {

  private final JsonAccessDeniedHandler accessDeniedHandler;
  private final JsonAuthenticationEntryPoint authenticationEntryPoint;
  private final JwtAuthenticationFilter jwtAuthenticationFilter;
  private final CustomUserDetailsService userDetailsService;

  @Bean
  public AuthenticationManager authenticationManager(
      final AuthenticationConfiguration configuration) {
    return configuration.getAuthenticationManager();
  }

  @Bean
  public AuthenticationProvider authenticationProvider(
      final PasswordEncoder passwordEncoder) {
    final DaoAuthenticationProvider provider =
        new DaoAuthenticationProvider(userDetailsService);
    provider.setPasswordEncoder(passwordEncoder);
    return provider;
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public SecurityFilterChain securityFilterChain(
      HttpSecurity httpSecurity,
      AuthenticationProvider authenticationProvider) {
    httpSecurity
        .csrf(AbstractHttpConfigurer::disable)
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .exceptionHandling(ex ->
            ex.authenticationEntryPoint(authenticationEntryPoint)
                .accessDeniedHandler(accessDeniedHandler))
        .authenticationProvider(authenticationProvider)
        .authorizeHttpRequests(auth ->
            auth.requestMatchers("/api/auth/**")
                .permitAll()
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/tours/**",
                    "/api/locations/**",
                    "/api/news/**",
                    "/api/v1/news/**",
                    "/api/v1/categories/**",
                    "/api/v1/tour-groups/**",
                    "/api/v1/tours/**",
                    "/api/v1/tour-destinations/**",
                    "/api/v1/tour-images/**",
                    "/api/v1/tour-schedules/**",
                    "/api/v1/news-images/**")
                .permitAll()
                .requestMatchers(
                    "/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html")
                .permitAll()
                .anyRequest()
                .authenticated())
        .addFilterBefore(
            jwtAuthenticationFilter,
            UsernamePasswordAuthenticationFilter.class);
    return httpSecurity.build();
  }
}
