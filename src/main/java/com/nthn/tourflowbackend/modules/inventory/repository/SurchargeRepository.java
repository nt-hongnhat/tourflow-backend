package com.nthn.tourflowbackend.modules.inventory.repository;

import com.nthn.tourflowbackend.modules.inventory.model.Surcharge;
import java.util.List;
import java.util.Optional;

public interface SurchargeRepository {

  void deleteById(Integer id);

  List<Surcharge> findAll();

  Optional<Surcharge> findById(Integer id);

  Optional<Surcharge> findByName(String name);

  Surcharge save(Surcharge surcharge);
}
