package com.nthn.tourflowbackend.modules.location.repository;

import com.nthn.tourflowbackend.modules.location.model.Province;
import java.util.List;
import java.util.Optional;

public interface ProvinceRepository {

  void deleteById(Integer id);

  List<Province> findAll();

  Optional<Province> findById(Integer id);

  Province save(Province province);
}
