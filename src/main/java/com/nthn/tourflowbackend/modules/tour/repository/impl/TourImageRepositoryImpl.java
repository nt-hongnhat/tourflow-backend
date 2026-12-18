package com.nthn.tourflowbackend.modules.tour.repository.impl;

import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourImageEntity;
import com.nthn.tourflowbackend.modules.tour.model.TourImage;
import com.nthn.tourflowbackend.modules.tour.repository.TourImageRepository;
import com.nthn.tourflowbackend.modules.tour.repository.jpa.TourImageJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TourImageRepositoryImpl implements TourImageRepository {

  private final TourImageJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByTourIdAndSortOrder(
      final Integer tourId, final Integer sortOrder) {
    return jpaRepository.existsByTour_IdAndSortOrder(tourId, sortOrder);
  }

  @Override
  public boolean existsByTourIdAndSortOrderAndIdNot(
      final Integer tourId, final Integer sortOrder, final Integer id) {
    return jpaRepository.existsByTour_IdAndSortOrderAndIdNot(
        tourId, sortOrder, id);
  }

  @Override
  public List<TourImage> findAllByTourIdOrderBySortOrder(final Integer tourId) {
    return jpaRepository.findAllByTour_IdOrderBySortOrderAsc(tourId).stream()
        .map(img -> (TourImage) img)
        .toList();
  }

  @Override
  public Optional<TourImage> findById(final Integer id) {
    return jpaRepository.findById(id).map(img -> img);
  }

  @Override
  public TourImage save(final TourImage tourImage) {
    return jpaRepository.save(toEntity(tourImage));
  }

  @Override
  public Page<TourImage> search(final Integer tourId, final Pageable pageable) {
    return jpaRepository.search(tourId, pageable).map(TourImage.class::cast);
  }

  private static TourImageEntity toEntity(final TourImage img) {
    if (img instanceof final TourImageEntity entity) {
      return entity;
    }
    final TourImageEntity entity = new TourImageEntity();
    entity.setId(img.getId());
    if (img.getTour() instanceof final TourEntity tour) {
      entity.setTour(tour);
    }
    entity.setImageUrl(img.getImageUrl());
    entity.setSortOrder(img.getSortOrder());
    return entity;
  }
}
