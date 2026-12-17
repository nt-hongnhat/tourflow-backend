package com.nthn.tourflowbackend.modules.profile.repository.impl;

import com.nthn.tourflowbackend.modules.profile.entity.AgencyEmployeeEntity;
import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import com.nthn.tourflowbackend.modules.profile.entity.EmployeeEntity;
import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployee;
import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployeeId;
import com.nthn.tourflowbackend.modules.profile.repository.AgencyEmployeeRepository;
import com.nthn.tourflowbackend.modules.profile.repository.jpa.AgencyEmployeeJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AgencyEmployeeRepositoryImpl implements AgencyEmployeeRepository {

  private final AgencyEmployeeJpaRepository jpaRepository;

  @Override
  public void deleteById(final AgencyEmployeeId id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<AgencyEmployee> findAllByAgencyId(final Integer agencyId) {
    return jpaRepository.findAllByAgency_Id(agencyId).stream()
        .map(ae -> (AgencyEmployee) ae)
        .toList();
  }

  @Override
  public List<AgencyEmployee> findAllByEmployeeId(final Integer employeeId) {
    return jpaRepository.findAllByEmployee_Id(employeeId).stream()
        .map(ae -> (AgencyEmployee) ae)
        .toList();
  }

  @Override
  public Optional<AgencyEmployee> findById(final AgencyEmployeeId id) {
    return jpaRepository.findById(id).map(ae -> ae);
  }

  @Override
  public AgencyEmployee save(final AgencyEmployee agencyEmployee) {
    return jpaRepository.save(toEntity(agencyEmployee));
  }

  private static AgencyEmployeeEntity toEntity(final AgencyEmployee ae) {
    if (ae instanceof final AgencyEmployeeEntity entity) {
      return entity;
    }
    final AgencyEmployeeEntity entity = new AgencyEmployeeEntity();
    entity.setId(ae.getId());
    switch (ae.getAgency()) {
      case final AgencyEntity agency -> entity.setAgency(agency);
      case null, default -> {}
    }
    if (ae.getEmployee() instanceof final EmployeeEntity employee) {
      entity.setEmployee(employee);
    }
    entity.setHireDate(ae.getHireDate());
    return entity;
  }
}
