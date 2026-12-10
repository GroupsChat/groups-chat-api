package com.groups.chat.groups_chat.service.auth;

import java.time.Duration;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

/**
 * Applies synchronized, bounded in-memory attempt windows to authentication operations.
 *
 * <p>Limits are tracked separately for each operation and remote address over a fixed 15-minute
 * interval. Expired entries are removed when the map approaches its capacity; if it remains full,
 * new address windows are denied. This limiter is process-local and is not a distributed quota.
 */
@Component
public class LoginAttemptLimiter {
  private static final int MAX_LOGIN_ATTEMPTS = 20;
  private static final int MAX_REGISTRATION_ATTEMPTS = 10;
  private static final int MAX_REFRESH_ATTEMPTS = 30;
  private static final int MAX_TRACKED_ADDRESSES = 10_000;
  private static final Duration WINDOW = Duration.ofMinutes(15);
  private final Map<String, AttemptWindow> windows = new LinkedHashMap<>();

  /**
   * Accounts for a login attempt from the given address.
   *
   * @param remoteAddress source address used as the login limit key
   * @return {@code true} while the address remains within the login window limit
   */
  public synchronized boolean allow(String remoteAddress) {
    return allow("login", remoteAddress, MAX_LOGIN_ATTEMPTS);
  }

  /**
   * Accounts for a registration attempt from the given address.
   *
   * @param remoteAddress source address used as the registration limit key
   * @return {@code true} while the address remains within the registration window limit
   */
  public synchronized boolean allowRegistration(String remoteAddress) {
    return allow("registration", remoteAddress, MAX_REGISTRATION_ATTEMPTS);
  }

  /**
   * Accounts for a refresh attempt from the given address.
   *
   * @param remoteAddress source address used as the refresh limit key
   * @return {@code true} while the address remains within the refresh window limit
   */
  public synchronized boolean allowRefresh(String remoteAddress) {
    return allow("refresh", remoteAddress, MAX_REFRESH_ATTEMPTS);
  }

  /**
   * Clears login window state after successful authentication.
   *
   * <p>Registration and refresh counters are intentionally unaffected.
   *
   * @param remoteAddress source address whose login counter should be removed
   */
  public synchronized void clear(String remoteAddress) {
    windows.remove(key("login", remoteAddress));
  }

  /**
   * Checks and updates the fixed window for one operation/address pair.
   *
   * @param operation operation namespace used to isolate counters
   * @param remoteAddress source address associated with the counter
   * @param maxAttempts maximum permitted attempts in one window
   * @return whether the attempt is allowed
   */
  private boolean allow(String operation, String remoteAddress, int maxAttempts) {
    Instant now = Instant.now();
    String key = key(operation, remoteAddress);
    AttemptWindow window = windows.get(key);
    if (window == null || window.startedAt().plus(WINDOW).isBefore(now)) {
      if (windows.size() >= MAX_TRACKED_ADDRESSES) {
        removeExpired(now);
      }
      if (windows.size() >= MAX_TRACKED_ADDRESSES) {
        return false;
      }
      windows.put(key, new AttemptWindow(now, 1));
      return true;
    }
    if (window.attempts() >= maxAttempts) {
      return false;
    }
    windows.put(key, new AttemptWindow(window.startedAt(), window.attempts() + 1));
    return true;
  }

  /**
   * Builds a key that keeps different operation counters separate for each address.
   *
   * @param operation operation namespace
   * @param remoteAddress source address
   * @return stable key for the in-memory window map
   */
  private String key(String operation, String remoteAddress) {
    return operation + ":" + remoteAddress;
  }

  /**
   * Removes windows whose fixed interval has elapsed.
   *
   * @param now timestamp used to determine which windows have expired
   */
  private void removeExpired(Instant now) {
    windows.entrySet().removeIf(entry -> entry.getValue().startedAt().plus(WINDOW).isBefore(now));
  }

  /**
   * Stores the beginning and attempt count for a single operation/address window.
   *
   * @param startedAt timestamp when this window began
   * @param attempts number of attempts recorded in the window
   */
  private record AttemptWindow(Instant startedAt, int attempts) {}
}
