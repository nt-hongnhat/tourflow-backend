package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourScheduleEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourScheduleJpaRepository
    extends JpaRepository<TourScheduleEntity, Integer> {

  List<TourScheduleEntity> findAllByTour_IdOrderByDayNumberAsc(Integer tourId);
}
