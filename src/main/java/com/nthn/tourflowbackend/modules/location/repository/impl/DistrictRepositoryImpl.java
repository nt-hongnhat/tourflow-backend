package com.nthn.tourflowbackend.modules.location.repository.impl;

import com.nthn.tourflowbackend.modules.location.entity.DistrictEntity;
import com.nthn.tourflowbackend.modules.location.entity.ProvinceEntity;
import com.nthn.tourflowbackend.modules.location.model.District;
import com.nthn.tourflowbackend.modules.location.repository.DistrictRepository;
import com.nthn.tourflowbackend.modules.location.repository.jpa.DistrictJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class DistrictRepositoryImpl implements DistrictRepository {

  private final DistrictJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByProvinceId(final Integer provinceId) {
    return jpaRepository.existsByProvince_Id(provinceId);
  }

  @Override
  public boolean existsByProvinceIdAndNameIgnoreCase(
      final Integer provinceId, final String name) {
    return jpaRepository.existsByProvince_IdAndNameIgnoreCase(provinceId, name);
  }

  @Override
  public boolean existsByProvinceIdAndNameIgnoreCaseAndIdNot(
      final Integer provinceId, final String name, final Integer id) {
    return jpaRepository.existsByProvince_IdAndNameIgnoreCaseAndIdNot(
        provinceId, name, id);
  }

  @Override
  public List<District> findAll() {
    return jpaRepository.findAll().stream().map(d -> (District) d).toList();
  }

  @Override
  public List<District> findAllByProvinceId(final Integer provinceId) {
    return jpaRepository.findAllByProvince_Id(provinceId).stream()
        .map(d -> (District) d)
        .toList();
  }

  @Override
  public Optional<District> findById(final Integer id) {
    return jpaRepository.findById(id).map(d -> d);
  }

  @Override
  public District save(final District district) {
    return jpaRepository.save(toEntity(district));
  }

  @Override
  public Page<District> search(
      final Integer provinceId, final String name, final Pageable pageable) {
    return jpaRepository
        .search(provinceId, name, pageable)
        .map(District.class::cast);
  }

  private static DistrictEntity toEntity(final District district) {
    if (district instanceof final DistrictEntity entity) {
      return entity;
    }
    final DistrictEntity entity = new DistrictEntity();
    entity.setId(district.getId());
    if (district.getProvince() instanceof final ProvinceEntity province) {
      entity.setProvince(province);
    }
    entity.setName(district.getName());
    return entity;
  }
}
