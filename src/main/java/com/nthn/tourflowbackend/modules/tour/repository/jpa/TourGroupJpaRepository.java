package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourGroupJpaRepository
    extends JpaRepository<TourGroupEntity, Integer> {

  boolean existsBySlug(String slug);

  List<TourGroupEntity> findAllByCategory_Id(Integer categoryId);

  Optional<TourGroupEntity> findBySlug(String slug);
}
