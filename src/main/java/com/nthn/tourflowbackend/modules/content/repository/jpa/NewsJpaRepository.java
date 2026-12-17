package com.nthn.tourflowbackend.modules.content.repository.jpa;

import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsJpaRepository extends JpaRepository<NewsEntity, Integer> {

  List<NewsEntity> findAllByActiveTrueOrderByCreatedDateDesc();

  List<NewsEntity> findAllByTourGroup_IdOrderByCreatedDateDesc(
      Integer tourGroupId);
}
