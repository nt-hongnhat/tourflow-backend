package com.nthn.tourflowbackend.common.audit;

import com.nthn.tourflowbackend.modules.iam.model.Account;
import java.util.Collection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Adapts an {@link Account} and its authorities to Spring Security's {@link
 * UserDetails} contract.
 *
 * <p>Credential and username lookup are not implemented yet; the corresponding
 * methods currently return {@code null}.
 */
@Getter
@Setter
@AllArgsConstructor
public class AccountPrincipal implements UserDetails {
  private final Account account;
  private final Collection<? extends GrantedAuthority> authorities;

  /**
   * Returns the credential expected by Spring Security.
   *
   * @return {@code null}; credential lookup is not implemented
   */
  @Override
  public String getPassword() {
    // TODO: Ensure the password is hashed before returning.
    return null;
  }

  /**
   * Returns the username expected by Spring Security.
   *
   * @return {@code null}; username lookup is not implemented
   */
  @Override
  public String getUsername() {
    // TODO: Return the username.
    return null;
  }

  /**
   * Indicates whether the user's account has expired.
   *
   * @return {@code true} if the user's account is valid (non-expired), {@code
   *     false} otherwise.
   */
  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  /**
   * Indicates whether the user is locked or unlocked.
   *
   * @return {@code true} if the user is not locked, {@code false} otherwise.
   */
  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  /**
   * Indicates whether the user's credentials (password) have expired.
   *
   * @return {@code true} if the user's credentials are valid (non-expired),
   *     {@code false} otherwise.
   */
  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  /**
   * Indicates whether the user is enabled or disabled.
   *
   * @return {@code true} if the user is enabled, {@code false} otherwise.
   */
  @Override
  public boolean isEnabled() {
    return true;
  }
}
