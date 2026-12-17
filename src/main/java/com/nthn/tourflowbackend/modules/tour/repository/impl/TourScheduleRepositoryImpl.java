package com.nthn.tourflowbackend.modules.tour.repository.impl;

import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourScheduleEntity;
import com.nthn.tourflowbackend.modules.tour.model.TourSchedule;
import com.nthn.tourflowbackend.modules.tour.repository.TourScheduleRepository;
import com.nthn.tourflowbackend.modules.tour.repository.jpa.TourScheduleJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TourScheduleRepositoryImpl implements TourScheduleRepository {

  private final TourScheduleJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<TourSchedule> findAllByTourIdOrderByDayNumber(
      final Integer tourId) {
    return jpaRepository.findAllByTour_IdOrderByDayNumberAsc(tourId).stream()
        .map(s -> (TourSchedule) s)
        .toList();
  }

  @Override
  public Optional<TourSchedule> findById(final Integer id) {
    return jpaRepository.findById(id).map(s -> s);
  }

  @Override
  public TourSchedule save(final TourSchedule schedule) {
    return jpaRepository.save(toEntity(schedule));
  }

  private static TourScheduleEntity toEntity(final TourSchedule schedule) {
    if (schedule instanceof final TourScheduleEntity entity) {
      return entity;
    }
    final TourScheduleEntity entity = new TourScheduleEntity();
    entity.setId(schedule.getId());
    if (schedule.getTour() instanceof final TourEntity tour) {
      entity.setTour(tour);
    }
    entity.setDayNumber(schedule.getDayNumber());
    entity.setTitle(schedule.getTitle());
    entity.setDescription(schedule.getDescription());
    return entity;
  }
}
