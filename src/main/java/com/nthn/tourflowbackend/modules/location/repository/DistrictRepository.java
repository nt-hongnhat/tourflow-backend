package com.nthn.tourflowbackend.modules.location.repository;

import com.nthn.tourflowbackend.modules.location.model.District;
import java.util.List;
import java.util.Optional;

public interface DistrictRepository {

  void deleteById(Integer id);

  List<District> findAll();

  List<District> findAllByProvinceId(Integer provinceId);

  Optional<District> findById(Integer id);

  District save(District district);
}
