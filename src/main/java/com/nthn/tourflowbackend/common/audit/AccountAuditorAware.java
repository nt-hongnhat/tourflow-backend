package com.nthn.tourflowbackend.common.audit;

import com.nthn.tourflowbackend.modules.iam.model.Account;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * Supplies the current account for persistence auditing.
 *
 * <p>Account resolution from the security principal and the configured
 * default-account lookup are not implemented yet, so this provider currently
 * returns an empty result.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class AccountAuditorAware implements AuditorAware<Account> {

  /**
   * A constant representing the key or attribute name used to reference and
   * retrieve the email field, notably in authentication and auditing processes.
   *
   * <p>This key is typically used when accessing user data within security
   * contexts or when fetching user details (e.g., email addresses) from
   * authentication providers (e.g., OAuth2). It acts as a standard identifier
   * to ensure consistent handling of email attributes across different parts of
   * the application.
   */
  public static final String EMAIL = "email";

  private final ApplicationContext applicationContext;

  //    @Value("${app.audit.default-admin-email}")
  //    private String defaultAdminEmail;

  /**
   * Resolves the account associated with the current authentication context.
   *
   * @return an empty optional until principal and default-account lookup are
   *     implemented
   */
  @NonNull
  @Override
  public Optional<Account> getCurrentAuditor() {

    log.debug("Getting current auditor...");
    final Authentication authentication =
        SecurityContextHolder.getContext().getAuthentication();
    // TODO: Retrieve the current auditor based on the authentication principal.
    //        userRetrievalService =
    // applicationContext.getBean(UserRetrievalService.class);
    // Use Optional to handle the authenticated user retrieval more concisely
    final Optional<Object> authOptional =
        Optional.ofNullable(authentication)
            .filter(Authentication::isAuthenticated)
            .map(Authentication::getPrincipal);

    if (authOptional.isPresent()) {
      final Object principal = authOptional.get();

      log.debug(
          "Found authentication principal: {}",
          principal.getClass().getSimpleName());

      // TODO: Handle different types of principals.
      //            switch (authOptional.get()) {
      //                case final AccountPrincipal userPrincipal -> {
      //                    final Account user = userPrincipal.getAccount();
      //
      //                    log.debug(
      //                            "AccountPrincipal found: userId={},
      // email={}",
      //
      // Optional.ofNullable(user).map(Persistable::getId).orElse(null),
      //
      // Optional.ofNullable(user).map(User::getEmail).orElse(null));
      //
      //                    return Optional.ofNullable(user)
      //                            .filter(u -> null != u.getId())
      //                            .map(u ->
      // userRetrievalService.findById(u.getId(), Function.identity()));
      //                }
      //                case final DefaultOAuth2User defaultOAuth2User -> {
      //                    return userRetrievalService
      //
      // .findByEmail(defaultOAuth2User.getAttribute(EMAIL),
      // Function.identity())
      //                            .or(this::getDefaultAdminUser);
      //                }
      //                default -> {
      //                }
      //            }
    }

    log.debug(
        "No audit account could be resolved; audit user will remain unset.");
    return getDefaultAdminUser();
  }

  /**
   * Provides the configured default auditor when that lookup is implemented.
   *
   * @return an empty optional; default-account lookup is not implemented
   */
  private Optional<Account> getDefaultAdminUser() {
    // TODO: Implement default admin user retrieval logic
    //        return userRetrievalService.findByEmail(defaultAdminEmail,
    // Function.identity());
    return Optional.empty();
  }
}
