package com.nthn.tourflowbackend.modules.content.repository.jpa;

import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface NewsJpaRepository extends JpaRepository<NewsEntity, Integer> {

  List<NewsEntity> findAllByActiveTrueOrderByCreatedDateDesc();

  List<NewsEntity> findAllByTourGroup_IdOrderByCreatedDateDesc(
      Integer tourGroupId);

  @Query(
      """
      select news from NewsEntity news
      where news.active = true
        and (:tourGroupId is null or news.tourGroup.id = :tourGroupId)
        and (:title is null or lower(news.title) like lower(concat('%', :title, '%')))
      """)
  Page<NewsEntity> searchActive(
      @Param("tourGroupId") Integer tourGroupId,
      @Param("title") String title,
      Pageable pageable);
}
