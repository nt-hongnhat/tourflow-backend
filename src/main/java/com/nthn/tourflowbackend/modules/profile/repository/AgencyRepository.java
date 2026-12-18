package com.nthn.tourflowbackend.modules.profile.repository;

import com.nthn.tourflowbackend.modules.profile.model.Agency;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AgencyRepository {

  void deleteById(Integer id);

  List<Agency> findAll();

  List<Agency> findAllActive();

  Optional<Agency> findById(Integer id);

  boolean existsByPhone(String phone);

  boolean existsByPhoneAndIdNot(String phone, Integer id);

  Page<Agency> search(
      String name, String phone, Boolean active, Pageable pageable);

  Agency save(Agency agency);
}
