package com.nthn.tourflowbackend.security.service.impl;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.model.AccountRole;
import com.nthn.tourflowbackend.modules.iam.model.RolePermission;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRoleRepository;
import com.nthn.tourflowbackend.modules.iam.repository.RolePermissionRepository;
import java.text.MessageFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Spring Security {@link UserDetailsService} implementation that resolves
 * application accounts by username or email and builds an authenticated
 * principal with role and permission authorities.
 *
 * <p>The service loads the matching account, retrieves all roles assigned to
 * that account, adds each role as a {@code ROLE_}-prefixed authority, and
 * includes all permissions granted through those roles. Duplicate authorities
 * are ignored while preserving the order in which authorities are discovered.
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
  private final AccountRepository accountRepository;
  private final AccountRoleRepository accountRoleRepository;
  private final RolePermissionRepository rolePermissionRepository;

  @Override
  @Transactional(readOnly = true)
  public UserDetails loadUserByUsername(final String username)
      throws UsernameNotFoundException {
    final Account account =
        accountRepository
            .findByUsername(username)
            .or(() -> accountRepository.findByEmail(username))
            .orElseThrow(() ->
                new UsernameNotFoundException(
                    MessageFormat.format("Account not found: {0}", username)));
    final Set<GrantedAuthority> authorities = new LinkedHashSet<>();
    final List<AccountRole> accountRoles =
        accountRoleRepository.findAllByAccountId(account.getId());
    accountRoles.forEach(accountRole -> {
      collectRoleAndPermissionAuthorities(accountRole, authorities);
    });
    return new AccountPrincipal(
        account.getId(),
        account.getUsername(),
        account.getEmail(),
        account.getPasswordHash(),
        authorities);
  }

  private void collectRoleAndPermissionAuthorities(
      final @NonNull AccountRole accountRole,
      final @NonNull Set<? super GrantedAuthority> authorities) {
    final Integer roleId = accountRole.getRole().getId();
    final String roleCode = accountRole.getRole().getCode();
    authorities.add(new SimpleGrantedAuthority("ROLE_%s".formatted(roleCode)));
    final List<RolePermission> rolePermissions =
        rolePermissionRepository.findAllByRoleId(roleId);
    rolePermissions.stream()
        .map(rolePermission ->
            new SimpleGrantedAuthority(
                rolePermission.getPermission().getCode()))
        .forEach(authorities::add);
  }
}
