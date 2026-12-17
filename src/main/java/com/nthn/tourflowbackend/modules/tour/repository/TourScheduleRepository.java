package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.TourSchedule;
import java.util.List;
import java.util.Optional;

public interface TourScheduleRepository {

  void deleteById(Integer id);

  List<TourSchedule> findAllByTourIdOrderByDayNumber(Integer tourId);

  Optional<TourSchedule> findById(Integer id);

  TourSchedule save(TourSchedule schedule);
}
