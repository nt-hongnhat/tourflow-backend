package com.nthn.tourflowbackend.modules.location.repository.impl;

import com.nthn.tourflowbackend.modules.location.entity.ProvinceEntity;
import com.nthn.tourflowbackend.modules.location.model.Province;
import com.nthn.tourflowbackend.modules.location.repository.ProvinceRepository;
import com.nthn.tourflowbackend.modules.location.repository.jpa.ProvinceJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ProvinceRepositoryImpl implements ProvinceRepository {

  private final ProvinceJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<Province> findAll() {
    return jpaRepository.findAll().stream().map(p -> (Province) p).toList();
  }

  @Override
  public Optional<Province> findById(final Integer id) {
    return jpaRepository.findById(id).map(p -> p);
  }

  @Override
  public boolean existsByNameIgnoreCase(final String name) {
    return jpaRepository.existsByNameIgnoreCase(name);
  }

  @Override
  public boolean existsByNameIgnoreCaseAndIdNot(
      final String name, final Integer id) {
    return jpaRepository.existsByNameIgnoreCaseAndIdNot(name, id);
  }

  @Override
  public Page<Province> search(final String name, final Pageable pageable) {
    return jpaRepository.search(name, pageable).map(p -> (Province) p);
  }

  @Override
  public Province save(final Province province) {
    return jpaRepository.save(toEntity(province));
  }

  private static ProvinceEntity toEntity(final Province province) {
    if (province instanceof final ProvinceEntity entity) {
      return entity;
    }
    final ProvinceEntity entity = new ProvinceEntity();
    entity.setId(province.getId());
    entity.setName(province.getName());
    return entity;
  }
}
