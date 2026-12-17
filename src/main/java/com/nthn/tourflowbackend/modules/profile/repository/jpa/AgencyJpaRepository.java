package com.nthn.tourflowbackend.modules.profile.repository.jpa;

import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgencyJpaRepository
    extends JpaRepository<AgencyEntity, Integer> {

  List<AgencyEntity> findAllByActiveTrue();
}
