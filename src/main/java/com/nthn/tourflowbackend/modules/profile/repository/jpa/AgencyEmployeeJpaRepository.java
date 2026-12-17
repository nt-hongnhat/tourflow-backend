package com.nthn.tourflowbackend.modules.profile.repository.jpa;

import com.nthn.tourflowbackend.modules.profile.entity.AgencyEmployeeEntity;
import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployeeId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgencyEmployeeJpaRepository
    extends JpaRepository<AgencyEmployeeEntity, AgencyEmployeeId> {

  List<AgencyEmployeeEntity> findAllByAgency_Id(Integer agencyId);

  List<AgencyEmployeeEntity> findAllByEmployee_Id(Integer employeeId);
}
