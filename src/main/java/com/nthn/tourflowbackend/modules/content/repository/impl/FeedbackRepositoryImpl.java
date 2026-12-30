package com.nthn.tourflowbackend.modules.content.repository.impl;

import com.nthn.tourflowbackend.modules.content.entity.FeedbackEntity;
import com.nthn.tourflowbackend.modules.content.model.Feedback;
import com.nthn.tourflowbackend.modules.content.repository.FeedbackRepository;
import com.nthn.tourflowbackend.modules.content.repository.jpa.FeedbackJpaRepository;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class FeedbackRepositoryImpl implements FeedbackRepository {

  private final FeedbackJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<Feedback> findAllByAccountIdOrderByCreatedDateDesc(
      final Integer accountId) {
    return jpaRepository
        .findAllByAccount_IdOrderByCreatedDateDesc(accountId)
        .stream()
        .map(Feedback.class::cast)
        .toList();
  }

  @Override
  public List<Feedback> findAllByTourIdOrderByCreatedDateDesc(
      final Integer tourId) {
    return jpaRepository.findAllByTour_IdOrderByCreatedDateDesc(tourId).stream()
        .map(Feedback.class::cast)
        .toList();
  }

  @Override
  public Page<Feedback> findPageByTourId(
      final Integer tourId, final Pageable pageable) {
    return jpaRepository
        .findAllByTour_IdOrderByCreatedDateDesc(tourId, pageable)
        .map(Feedback.class::cast);
  }

  @Override
  public Optional<Feedback> findById(final Integer id) {
    return jpaRepository.findById(id).map(Feedback.class::cast);
  }

  @Override
  public Feedback save(final Feedback feedback) {
    return jpaRepository.save(toEntity(feedback));
  }

  private static FeedbackEntity toEntity(final Feedback feedback) {
    if (feedback instanceof final FeedbackEntity entity) {
      return entity;
    }
    final FeedbackEntity entity = new FeedbackEntity();
    entity.setId(feedback.getId());
    switch (feedback.getTour()) {
      case final TourEntity tour -> entity.setTour(tour);
      case null, default -> {}
    }
    if (feedback.getAccount() instanceof final AccountEntity account) {
      entity.setAccount(account);
    }
    entity.setContent(feedback.getContent());
    entity.setRating(feedback.getRating());
    entity.setCreatedDate(
        feedback.getCreatedDate().orElse(LocalDateTime.now()));
    return entity;
  }
}
