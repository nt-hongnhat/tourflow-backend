package com.nthn.tourflowbackend.modules.location.repository;

import com.nthn.tourflowbackend.modules.location.model.Place;
import java.util.List;
import java.util.Optional;

public interface PlaceRepository {

  void deleteById(Integer id);

  List<Place> findAll();

  List<Place> findAllByDistrictId(Integer districtId);

  Optional<Place> findById(Integer id);

  Place save(Place place);
}
