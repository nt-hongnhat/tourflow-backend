package com.nthn.tourflowbackend.modules.profile.repository.jpa;

import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerJpaRepository
    extends JpaRepository<CustomerEntity, Integer> {

  Optional<CustomerEntity> findByAccount_Id(Integer accountId);

  Optional<CustomerEntity> findByPhone(String phone);
}
