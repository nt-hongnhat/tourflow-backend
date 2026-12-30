package com.nthn.tourflowbackend.modules.inventory.repository.impl;

import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.jpa.TourDepartureJpaRepository;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TourDepartureRepositoryImpl implements TourDepartureRepository {

  private final TourDepartureJpaRepository jpaRepository;

  @Override
  public List<TourDeparture> findAllByTourId(final Integer tourId) {
    return jpaRepository.findAllByTour_Id(tourId).stream()
        .map(TourDeparture.class::cast)
        .toList();
  }

  @Override
  public Optional<TourDeparture> findById(final Integer id) {
    return jpaRepository.findById(id).map(departure -> departure);
  }

  @Override
  public Optional<TourDeparture> findByIdForUpdate(final Integer id) {
    return jpaRepository.findByIdForUpdate(id).map(departure -> departure);
  }

  @Override
  public List<TourDeparture> findUpcomingByTourId(
      final Integer tourId, final LocalDate fromDate) {
    return jpaRepository
        .findAllByTour_IdAndDepartureDateGreaterThanEqualOrderByDepartureDateAsc(
            tourId, fromDate)
        .stream()
        .map(TourDeparture.class::cast)
        .toList();
  }

  @Override
  public Page<TourDeparture> search(
      final Integer tourId,
      final LocalDate departureDateFrom,
      final LocalDate departureDateTo,
      final String status,
      final Pageable pageable) {
    return jpaRepository
        .search(tourId, departureDateFrom, departureDateTo, status, pageable)
        .map(TourDeparture.class::cast);
  }

  @Override
  public TourDeparture save(final TourDeparture departure) {
    return jpaRepository.save(toEntity(departure));
  }

  private static TourDepartureEntity toEntity(final TourDeparture departure) {
    if (departure instanceof final TourDepartureEntity entity) {
      return entity;
    }
    final TourDepartureEntity entity = new TourDepartureEntity();
    entity.setId(departure.getId());
    if (departure.getTour() instanceof final TourEntity tourEntity) {
      entity.setTour(tourEntity);
    }
    entity.setDepartureDate(departure.getDepartureDate());
    entity.setReturnDate(departure.getReturnDate());
    entity.setMaxSlot(departure.getMaxSlot());
    entity.setAvailableSlot(departure.getAvailableSlot());
    entity.setStatus(departure.getStatus());
    return entity;
  }
}
