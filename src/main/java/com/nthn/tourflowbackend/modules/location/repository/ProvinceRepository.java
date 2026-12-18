package com.nthn.tourflowbackend.modules.location.repository;

import com.nthn.tourflowbackend.modules.location.model.Province;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProvinceRepository {

  void deleteById(Integer id);

  List<Province> findAll();

  Optional<Province> findById(Integer id);

  boolean existsByNameIgnoreCase(String name);

  boolean existsByNameIgnoreCaseAndIdNot(String name, Integer id);

  Page<Province> search(String name, Pageable pageable);

  Province save(Province province);
}
