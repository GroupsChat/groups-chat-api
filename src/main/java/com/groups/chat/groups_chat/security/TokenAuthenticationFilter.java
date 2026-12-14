package com.groups.chat.groups_chat.security;

import com.groups.chat.groups_chat.service.auth.SessionService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Resolves bearer access tokens and installs verified principals in the security context.
 *
 * <p>The filter runs once per servlet request. A present bearer token is validated through {@link
 * SessionService}; only an active session and account produce an authentication object. Requests
 * without a valid token continue unauthenticated so the security chain can apply its
 * endpoint-specific access rules.
 */
@Component
public class TokenAuthenticationFilter extends OncePerRequestFilter {
  private final SessionService sessionService;

  /**
   * Creates the filter with the service responsible for token and session validation.
   *
   * @param sessionService authenticates access tokens against persisted session state
   */
  public TokenAuthenticationFilter(SessionService sessionService) {
    this.sessionService = sessionService;
  }

  /**
   * Authenticates a bearer token when present, then continues the servlet filter chain.
   *
   * @param request incoming servlet request
   * @param response outgoing servlet response
   * @param filterChain remaining filters to invoke
   * @throws ServletException if a downstream filter fails
   * @throws IOException if request processing or the response fails
   */
  @Override
  protected void doFilterInternal(
      HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws ServletException, IOException {
    String authorization = request.getHeader("Authorization");
    if (authorization != null && authorization.startsWith("Bearer ")) {
      String rawToken = authorization.substring("Bearer ".length());
      sessionService
          .authenticateAccessToken(rawToken)
          .ifPresent(user -> {
            var authentication =
                new UsernamePasswordAuthenticationToken(
                    user, null, List.of(new SimpleGrantedAuthority("ROLE_" + user.role().name())));
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authentication);
          });
    }
    filterChain.doFilter(request, response);
  }
}
