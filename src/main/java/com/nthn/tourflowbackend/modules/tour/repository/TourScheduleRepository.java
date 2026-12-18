package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.TourSchedule;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TourScheduleRepository {

  void deleteById(Integer id);

  boolean existsByTourIdAndDayNumber(Integer tourId, Integer dayNumber);

  boolean existsByTourIdAndDayNumberAndIdNot(
      Integer tourId, Integer dayNumber, Integer id);

  List<TourSchedule> findAllByTourIdOrderByDayNumber(Integer tourId);

  Optional<TourSchedule> findById(Integer id);

  TourSchedule save(TourSchedule schedule);

  /** Searches active schedules by optional tour and day filters. */
  Page<TourSchedule> search(
      Integer tourId, Integer dayNumber, Pageable pageable);
}
