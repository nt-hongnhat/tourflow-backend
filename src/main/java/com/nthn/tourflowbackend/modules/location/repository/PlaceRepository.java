package com.nthn.tourflowbackend.modules.location.repository;

import com.nthn.tourflowbackend.modules.location.model.Place;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PlaceRepository {

  void deleteById(Integer id);

  /**
   * Checks for active tour or itinerary references to a place.
   *
   * @param placeId place identifier
   * @return whether an active tour uses the place
   */
  boolean existsByActiveTourReference(Integer placeId);

  boolean existsByDistrictId(Integer districtId);

  List<Place> findAll();

  List<Place> findAllByDistrictId(Integer districtId);

  Optional<Place> findById(Integer id);

  Place save(Place place);

  Page<Place> search(Integer districtId, String name, Pageable pageable);
}
