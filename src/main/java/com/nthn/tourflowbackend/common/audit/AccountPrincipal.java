package com.nthn.tourflowbackend.common.audit;

import java.util.Collection;
import java.util.Collections;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Spring Security principal representing an application account.
 *
 * <p>Encapsulates the account identifier, email address, username, password
 * hash, and granted authorities required to integrate an account with the
 * {@link UserDetails} contract. The granted authorities are exposed as an
 * unmodifiable collection, and the password returned by {@link #getPassword()}
 * is the stored password hash.
 *
 * <p>Intended for use as the authenticated principal in security contexts and
 * authorization checks.
 */
public record AccountPrincipal(
    Integer accountId,
    String username,
    String email,
    String passwordHash,
    Collection<? extends GrantedAuthority> authorities)
    implements UserDetails {

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return Collections.unmodifiableCollection(authorities);
  }

  @Override
  public String getPassword() {
    return passwordHash;
  }

  @Override
  public String getUsername() {
    return username;
  }
}
