package com.nthn.tourflowbackend.modules.tour.repository.impl;

import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import com.nthn.tourflowbackend.modules.tour.repository.jpa.TourJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TourRepositoryImpl implements TourRepository {

  private final TourJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<Tour> findAll() {
    return jpaRepository.findAll().stream().map(t -> (Tour) t).toList();
  }

  @Override
  public List<Tour> findAllActive() {
    return jpaRepository.findAllByActiveTrue().stream()
        .map(t -> (Tour) t)
        .toList();
  }

  @Override
  public List<Tour> findAllByTourGroupId(final Integer tourGroupId) {
    return jpaRepository.findAllByTourGroup_Id(tourGroupId).stream()
        .map(t -> (Tour) t)
        .toList();
  }

  @Override
  public Optional<Tour> findById(final Integer id) {
    return jpaRepository.findById(id).map(t -> t);
  }

  @Override
  public Tour save(final Tour tour) {
    return jpaRepository.save(toEntity(tour));
  }

  @Override
  public Page<Tour> search(
      final Integer tourGroupId,
      final Integer departurePlaceId,
      final Integer destinationPlaceId,
      final String name,
      final Boolean active,
      final Pageable pageable) {
    return jpaRepository
        .search(
            tourGroupId,
            departurePlaceId,
            destinationPlaceId,
            name,
            active,
            pageable)
        .map(Tour.class::cast);
  }

  private static TourEntity toEntity(final Tour tour) {
    if (tour instanceof final TourEntity entity) {
      return entity;
    }
    final TourEntity entity = new TourEntity();
    entity.setId(tour.getId());
    switch (tour.getTourGroup()) {
      case final TourGroupEntity group -> entity.setTourGroup(group);
      case null, default -> {}
    }
    switch (tour.getDeparturePlace()) {
      case final PlaceEntity dep -> entity.setDeparturePlace(dep);
      case null, default -> {}
    }
    if (tour.getDestinationPlace() instanceof final PlaceEntity dest) {
      entity.setDestinationPlace(dest);
    }
    entity.setName(tour.getName());
    entity.setDays(tour.getDays());
    entity.setNights(tour.getNights());
    entity.setTransport(tour.getTransport());
    entity.setDescription(tour.getDescription());
    entity.setActive(tour.getActive());
    return entity;
  }
}
