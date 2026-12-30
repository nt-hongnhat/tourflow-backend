package com.nthn.tourflowbackend.modules.inventory.repository;

import com.nthn.tourflowbackend.modules.inventory.model.Surcharge;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SurchargeRepository {

  void deleteById(Integer id);

  List<Surcharge> findAll();

  Optional<Surcharge> findById(Integer id);

  Optional<Surcharge> findByName(String name);

  /** Searches active surcharges by an optional name fragment. */
  Page<Surcharge> search(String name, Pageable pageable);

  Surcharge save(Surcharge surcharge);
}
