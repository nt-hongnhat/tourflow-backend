package com.nthn.tourflowbackend.modules.profile.repository;

import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployee;
import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployeeId;
import java.util.List;
import java.util.Optional;

public interface AgencyEmployeeRepository {

  void deleteById(AgencyEmployeeId id);

  List<AgencyEmployee> findAllByAgencyId(Integer agencyId);

  List<AgencyEmployee> findAllByEmployeeId(Integer employeeId);

  Optional<AgencyEmployee> findById(AgencyEmployeeId id);

  AgencyEmployee save(AgencyEmployee agencyEmployee);
}
