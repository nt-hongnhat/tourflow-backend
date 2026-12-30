package com.nthn.tourflowbackend.modules.inventory.repository.impl;

import com.nthn.tourflowbackend.modules.inventory.entity.SurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.model.Surcharge;
import com.nthn.tourflowbackend.modules.inventory.repository.SurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.jpa.SurchargeJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SurchargeRepositoryImpl implements SurchargeRepository {

  private final SurchargeJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<Surcharge> findAll() {
    return jpaRepository.findAll().stream().map(s -> (Surcharge) s).toList();
  }

  @Override
  public Optional<Surcharge> findById(final Integer id) {
    return jpaRepository.findById(id).map(s -> s);
  }

  @Override
  public Optional<Surcharge> findByName(final String name) {
    return jpaRepository.findByName(name).map(s -> s);
  }

  @Override
  public Page<Surcharge> search(final String name, final Pageable pageable) {
    return jpaRepository.search(name, pageable).map(Surcharge.class::cast);
  }

  @Override
  public Surcharge save(final Surcharge surcharge) {
    return jpaRepository.save(toEntity(surcharge));
  }

  private static SurchargeEntity toEntity(final Surcharge surcharge) {
    if (surcharge instanceof final SurchargeEntity entity) {
      return entity;
    }
    final SurchargeEntity entity = new SurchargeEntity();
    entity.setId(surcharge.getId());
    entity.setName(surcharge.getName());
    entity.setValue(surcharge.getValue());
    return entity;
  }
}
