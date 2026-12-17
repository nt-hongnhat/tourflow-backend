package com.nthn.tourflowbackend.modules.iam.repository;

import com.nthn.tourflowbackend.modules.iam.model.AccountRole;
import com.nthn.tourflowbackend.modules.iam.model.AccountRoleId;
import java.util.List;
import java.util.Optional;

public interface AccountRoleRepository {

  void deleteById(AccountRoleId id);

  List<AccountRole> findAllByAccountId(Integer accountId);

  List<AccountRole> findAllByRoleId(Integer roleId);

  Optional<AccountRole> findById(AccountRoleId id);

  AccountRole save(AccountRole accountRole);
}
