package com.groups.chat.groups_chat.config;

import com.groups.chat.groups_chat.security.TokenAuthenticationFilter;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configures stateless HTTP authentication and authorization for the API.
 *
 * <p>Registration, login, refresh and instance discovery are public; all other routes require a
 * valid bearer access token. The custom token filter populates the security context, while
 * authentication and authorization failures are returned using the Problem Details media type.
 */
@Configuration
public class SecurityConfiguration {

  /**
   * Disables automatic servlet-container registration of the authentication filter.
   *
   * <p>The filter is installed explicitly in the Spring Security chain, so enabling both
   * registrations would process a request twice and could produce inconsistent authentication
   * state.
   */
  @Bean
  FilterRegistrationBean<TokenAuthenticationFilter> tokenFilterRegistration(
      TokenAuthenticationFilter tokenAuthenticationFilter) {
    FilterRegistrationBean<TokenAuthenticationFilter> registration =
        new FilterRegistrationBean<>(tokenAuthenticationFilter);
    registration.setEnabled(false);
    return registration;
  }

  /**
   * Builds the security chain with public authentication/discovery routes and protected routes.
   *
   * @param http Spring Security HTTP configuration
   * @param tokenAuthenticationFilter filter that resolves bearer access tokens
   * @return the configured stateless security chain
   * @throws Exception if Spring Security cannot build the chain
   */
  @Bean
  SecurityFilterChain securityFilterChain(
      HttpSecurity http, TokenAuthenticationFilter tokenAuthenticationFilter) throws Exception {
    http.csrf(csrf -> csrf.disable())
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(requests ->
            requests
                .requestMatchers(HttpMethod.POST, "/auth/register", "/auth/login", "/auth/refresh")
                .permitAll()
                .requestMatchers(HttpMethod.GET, "/instance/info")
                .permitAll()
                .anyRequest()
                .authenticated())
        .exceptionHandling(exceptions ->
            exceptions
                .authenticationEntryPoint((request, response, cause) ->
                    writeProblem(
                        response,
                        HttpStatus.UNAUTHORIZED,
                        "UNAUTHORIZED",
                        "Authentication is required"))
                .accessDeniedHandler((request, response, cause) ->
                    writeProblem(response, HttpStatus.FORBIDDEN, "FORBIDDEN", "Access is denied")))
        .addFilterBefore(tokenAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
    return http.build();
  }

  /**
   * Writes a small Problem Details response for failures raised by the security chain.
   *
   * @param response servlet response to populate
   * @param status HTTP status to return
   * @param code stable application error code and response title
   * @param detail client-facing explanation of the failure
   * @throws IOException if the response body cannot be written
   */
  private void writeProblem(
      HttpServletResponse response, HttpStatus status, String code, String detail)
      throws IOException {
    response.setStatus(status.value());
    response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
    response
        .getWriter()
        .printf(
            "{\"type\":\"about:blank\",\"title\":\"%s\",\"status\":%d,\"code\":\"%s\",\"detail\":\"%s\"}",
            code, status.value(), code, detail);
  }
}
