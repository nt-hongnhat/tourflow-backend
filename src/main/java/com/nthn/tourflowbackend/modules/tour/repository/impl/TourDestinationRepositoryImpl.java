package com.nthn.tourflowbackend.modules.tour.repository.impl;

import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.model.TourDestination;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import com.nthn.tourflowbackend.modules.tour.repository.TourDestinationRepository;
import com.nthn.tourflowbackend.modules.tour.repository.jpa.TourDestinationJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TourDestinationRepositoryImpl
    implements TourDestinationRepository {

  private final TourDestinationJpaRepository jpaRepository;

  @Override
  public void deleteById(final TourDestinationId id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByIdIncludingDeleted(final TourDestinationId id) {
    return jpaRepository.existsByIdIncludingDeleted(id.tourId(), id.placeId());
  }

  @Override
  public boolean existsByTourIdAndVisitOrder(
      final Integer tourId, final Integer visitOrder) {
    return jpaRepository.existsByTour_IdAndVisitOrder(tourId, visitOrder);
  }

  @Override
  public boolean existsByTourIdAndVisitOrderAndIdNot(
      final Integer tourId,
      final Integer visitOrder,
      final TourDestinationId id) {
    return jpaRepository.existsByTour_IdAndVisitOrderAndIdNot(
        tourId, visitOrder, id);
  }

  @Override
  public List<TourDestination> findAllByPlaceId(final Integer placeId) {
    return jpaRepository.findAllByPlace_Id(placeId).stream()
        .map(td -> (TourDestination) td)
        .toList();
  }

  @Override
  public List<TourDestination> findAllByTourIdOrderByVisitOrder(
      final Integer tourId) {
    return jpaRepository.findAllByTour_IdOrderByVisitOrderAsc(tourId).stream()
        .map(td -> (TourDestination) td)
        .toList();
  }

  @Override
  public Optional<TourDestination> findById(final TourDestinationId id) {
    return jpaRepository.findById(id).map(td -> td);
  }

  @Override
  public TourDestination save(final TourDestination tourDestination) {
    return jpaRepository.save(toEntity(tourDestination));
  }

  @Override
  public Page<TourDestination> search(
      final Integer tourId, final Integer placeId, final Pageable pageable) {
    return jpaRepository
        .search(tourId, placeId, pageable)
        .map(TourDestination.class::cast);
  }

  private static TourDestinationEntity toEntity(final TourDestination td) {
    if (td instanceof final TourDestinationEntity entity) {
      return entity;
    }
    final TourDestinationEntity entity = new TourDestinationEntity();
    entity.setId(td.getId());
    switch (td.getTour()) {
      case final TourEntity tour -> entity.setTour(tour);
      case null, default -> {}
    }
    if (td.getPlace() instanceof final PlaceEntity place) {
      entity.setPlace(place);
    }
    entity.setVisitOrder(td.getVisitOrder());
    return entity;
  }
}
