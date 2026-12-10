package com.groups.chat.groups_chat.security;

import com.groups.chat.groups_chat.model.enums.UserRole;
import java.security.Principal;
import java.util.UUID;

/**
 * Immutable authenticated identity attached to a verified access-token session.
 *
 * <p>Spring Security uses this principal for request authorization and controller injection. It
 * contains only the user's public identity, role and current session identifier, never raw token
 * values or password data.
 *
 * @param id persisted user identifier
 * @param username display username associated with the account
 * @param role role used to grant application authorities
 * @param sessionId authenticated session associated with the access token
 */
public record AuthenticatedUser(UUID id, String username, UserRole role, UUID sessionId)
    implements Principal {
  /**
   * Returns the username used by Spring Security to identify this principal.
   *
   * @return the account's display username
   */
  @Override
  public String getName() {
    return username;
  }
}
