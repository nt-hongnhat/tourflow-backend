package com.nthn.tourflowbackend.modules.content.repository.jpa;

import com.nthn.tourflowbackend.modules.content.entity.FeedbackEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackJpaRepository
    extends JpaRepository<FeedbackEntity, Integer> {

  List<FeedbackEntity> findAllByAccount_IdOrderByCreatedDateDesc(
      Integer accountId);

  List<FeedbackEntity> findAllByTour_IdOrderByCreatedDateDesc(Integer tourId);

  Page<FeedbackEntity> findAllByTour_IdOrderByCreatedDateDesc(
      Integer tourId, Pageable pageable);
}
