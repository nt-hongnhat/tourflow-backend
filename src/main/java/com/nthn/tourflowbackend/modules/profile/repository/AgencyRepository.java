package com.nthn.tourflowbackend.modules.profile.repository;

import com.nthn.tourflowbackend.modules.profile.model.Agency;
import java.util.List;
import java.util.Optional;

public interface AgencyRepository {

  void deleteById(Integer id);

  List<Agency> findAll();

  List<Agency> findAllActive();

  Optional<Agency> findById(Integer id);

  Agency save(Agency agency);
}
