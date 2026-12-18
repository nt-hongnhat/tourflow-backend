package com.nthn.tourflowbackend.modules.profile.repository.impl;

import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import com.nthn.tourflowbackend.modules.profile.repository.AgencyRepository;
import com.nthn.tourflowbackend.modules.profile.repository.jpa.AgencyJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
  public boolean existsByPhone(final String phone) {
    return jpaRepository.existsByPhone(phone);
  }

  @Override
  public boolean existsByPhoneAndIdNot(final String phone, final Integer id) {
    return jpaRepository.existsByPhoneAndIdNot(phone, id);
  }

  @Override
  public Page<Agency> search(
      final String name,
      final String phone,
      final Boolean active,
      final Pageable pageable) {
    return jpaRepository
        .search(name, phone, active, pageable)
        .map(a -> (Agency) a);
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
