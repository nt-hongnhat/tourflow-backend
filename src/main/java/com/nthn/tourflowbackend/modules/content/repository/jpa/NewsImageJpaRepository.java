package com.nthn.tourflowbackend.modules.content.repository.jpa;

import com.nthn.tourflowbackend.modules.content.entity.NewsImageEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsImageJpaRepository
    extends JpaRepository<NewsImageEntity, Integer> {

  List<NewsImageEntity> findAllByNews_IdOrderBySortOrderAsc(Integer newsId);
}
