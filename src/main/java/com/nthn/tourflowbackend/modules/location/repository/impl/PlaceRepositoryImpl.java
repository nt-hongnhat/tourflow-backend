package com.nthn.tourflowbackend.modules.location.repository.impl;

import com.nthn.tourflowbackend.modules.location.entity.DistrictEntity;
import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import com.nthn.tourflowbackend.modules.location.repository.jpa.PlaceJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PlaceRepositoryImpl implements PlaceRepository {

  private final PlaceJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<Place> findAll() {
    return jpaRepository.findAll().stream().map(p -> (Place) p).toList();
  }

  @Override
  public List<Place> findAllByDistrictId(final Integer districtId) {
    return jpaRepository.findAllByDistrict_Id(districtId).stream()
        .map(p -> (Place) p)
        .toList();
  }

  @Override
  public Optional<Place> findById(final Integer id) {
    return jpaRepository.findById(id).map(p -> p);
  }

  @Override
  public boolean existsByActiveTourReference(final Integer placeId) {
    return jpaRepository.existsByActiveTourReference(placeId)
        || jpaRepository.existsByActiveTourDestination(placeId);
  }

  @Override
  public boolean existsByDistrictId(final Integer districtId) {
    return jpaRepository.existsByDistrict_Id(districtId);
  }

  @Override
  public Place save(final Place place) {
    return jpaRepository.save(toEntity(place));
  }

  @Override
  public Page<Place> search(
      final Integer districtId, final String name, final Pageable pageable) {
    return jpaRepository.search(districtId, name, pageable).map(p -> (Place) p);
  }

  private static PlaceEntity toEntity(final Place place) {
    if (place instanceof final PlaceEntity entity) {
      return entity;
    }
    final PlaceEntity entity = new PlaceEntity();
    entity.setId(place.getId());
    if (place.getDistrict() instanceof final DistrictEntity district) {
      entity.setDistrict(district);
    }
    entity.setName(place.getName());
    entity.setAddress(place.getAddress());
    entity.setDescription(place.getDescription());
    return entity;
  }
}
