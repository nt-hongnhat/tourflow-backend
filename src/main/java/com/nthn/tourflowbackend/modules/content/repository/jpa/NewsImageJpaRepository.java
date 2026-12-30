package com.nthn.tourflowbackend.modules.content.repository.jpa;

import com.nthn.tourflowbackend.modules.content.entity.NewsImageEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsImageJpaRepository
    extends JpaRepository<NewsImageEntity, Integer> {

  List<NewsImageEntity> findAllByNews_IdOrderBySortOrderAsc(Integer newsId);

  boolean existsByNews_Id(Integer newsId);

  Page<NewsImageEntity> findAllByNews_IdOrderBySortOrderAsc(
      Integer newsId, Pageable pageable);
}
