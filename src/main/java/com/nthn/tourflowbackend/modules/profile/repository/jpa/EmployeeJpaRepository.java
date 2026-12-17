package com.nthn.tourflowbackend.modules.profile.repository.jpa;

import com.nthn.tourflowbackend.modules.profile.entity.EmployeeEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeJpaRepository
    extends JpaRepository<EmployeeEntity, Integer> {

  Optional<EmployeeEntity> findByAccount_Id(Integer accountId);

  Optional<EmployeeEntity> findByPhone(String phone);
}
