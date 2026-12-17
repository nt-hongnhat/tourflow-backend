package com.nthn.tourflowbackend.modules.iam.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.time.LocalDateTime;

public interface AccountRole extends CustomAuditable<AccountRoleId> {

  Account getAccount();

  AccountRole setAccount(Account account);

  LocalDateTime getAssignedAt();

  AccountRole setAssignedAt(LocalDateTime assignedAt);

  Role getRole();

  AccountRole setRole(Role role);
}
