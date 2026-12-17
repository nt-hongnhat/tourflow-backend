package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourJpaRepository extends JpaRepository<TourEntity, Integer> {

  List<TourEntity> findAllByActiveTrue();

  List<TourEntity> findAllByTourGroup_Id(Integer tourGroupId);
}
