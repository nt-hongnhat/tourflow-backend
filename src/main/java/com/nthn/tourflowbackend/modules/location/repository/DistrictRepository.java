package com.nthn.tourflowbackend.modules.location.repository;

import com.nthn.tourflowbackend.modules.location.model.District;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DistrictRepository {

  void deleteById(Integer id);

  boolean existsByProvinceId(Integer provinceId);

  boolean existsByProvinceIdAndNameIgnoreCase(Integer provinceId, String name);

  boolean existsByProvinceIdAndNameIgnoreCaseAndIdNot(
      Integer provinceId, String name, Integer id);

  List<District> findAll();

  List<District> findAllByProvinceId(Integer provinceId);

  Optional<District> findById(Integer id);

  District save(District district);

  Page<District> search(Integer provinceId, String name, Pageable pageable);
}
