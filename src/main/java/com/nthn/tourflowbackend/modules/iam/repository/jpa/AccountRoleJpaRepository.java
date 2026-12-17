package com.nthn.tourflowbackend.modules.iam.repository.jpa;

import com.nthn.tourflowbackend.modules.iam.entity.AccountRoleEntity;
import com.nthn.tourflowbackend.modules.iam.model.AccountRoleId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRoleJpaRepository
    extends JpaRepository<AccountRoleEntity, AccountRoleId> {

  List<AccountRoleEntity> findAllByAccount_Id(Integer accountId);

  List<AccountRoleEntity> findAllByRole_Id(Integer roleId);
}
