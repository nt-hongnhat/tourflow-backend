package com.nthn.tourflowbackend.modules.profile.repository.impl;

import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import com.nthn.tourflowbackend.modules.profile.repository.AgencyRepository;
import com.nthn.tourflowbackend.modules.profile.repository.jpa.AgencyJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AgencyRepositoryImpl implements AgencyRepository {

  private final AgencyJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<Agency> findAll() {
    return jpaRepository.findAll().stream().map(a -> (Agency) a).toList();
  }

  @Override
  public List<Agency> findAllActive() {
    return jpaRepository.findAllByActiveTrue().stream()
        .map(a -> (Agency) a)
        .toList();
  }

  @Override
  public Optional<Agency> findById(final Integer id) {
    return jpaRepository.findById(id).map(a -> a);
  }

  @Override
  public Agency save(final Agency agency) {
    return jpaRepository.save(toEntity(agency));
  }

  private static AgencyEntity toEntity(final Agency agency) {
    if (agency instanceof final AgencyEntity entity) {
      return entity;
    }
    final AgencyEntity entity = new AgencyEntity();
    entity.setId(agency.getId());
    entity.setName(agency.getName());
    entity.setPhone(agency.getPhone());
    entity.setAddress(agency.getAddress());
    entity.setActive(agency.getActive());
    return entity;
  }
}
