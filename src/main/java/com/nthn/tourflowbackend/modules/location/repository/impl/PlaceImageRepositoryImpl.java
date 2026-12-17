package com.nthn.tourflowbackend.modules.location.repository.impl;

import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.entity.PlaceImageEntity;
import com.nthn.tourflowbackend.modules.location.model.PlaceImage;
import com.nthn.tourflowbackend.modules.location.repository.PlaceImageRepository;
import com.nthn.tourflowbackend.modules.location.repository.jpa.PlaceImageJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PlaceImageRepositoryImpl implements PlaceImageRepository {

  private final PlaceImageJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<PlaceImage> findAllByPlaceIdOrderBySortOrder(
      final Integer placeId) {
    return jpaRepository.findAllByPlace_IdOrderBySortOrderAsc(placeId).stream()
        .map(img -> (PlaceImage) img)
        .toList();
  }

  @Override
  public Optional<PlaceImage> findById(final Integer id) {
    return jpaRepository.findById(id).map(img -> img);
  }

  @Override
  public PlaceImage save(final PlaceImage placeImage) {
    return jpaRepository.save(toEntity(placeImage));
  }

  private static PlaceImageEntity toEntity(final PlaceImage placeImage) {
    if (placeImage instanceof final PlaceImageEntity entity) {
      return entity;
    }
    final PlaceImageEntity entity = new PlaceImageEntity();
    entity.setId(placeImage.getId());
    if (placeImage.getPlace() instanceof final PlaceEntity place) {
      entity.setPlace(place);
    }
    entity.setImageUrl(placeImage.getImageUrl());
    entity.setSortOrder(placeImage.getSortOrder());
    return entity;
  }
}
