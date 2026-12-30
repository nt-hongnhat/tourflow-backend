package com.nthn.tourflowbackend.modules.content.service.impl;

import com.nthn.tourflowbackend.common.constant.message.ContentMessageCode;
import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.BusinessException;
import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackResponse;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackUpdateRequest;
import com.nthn.tourflowbackend.modules.content.entity.FeedbackEntity;
import com.nthn.tourflowbackend.modules.content.mapper.FeedbackMapper;
import com.nthn.tourflowbackend.modules.content.model.Feedback;
import com.nthn.tourflowbackend.modules.content.repository.FeedbackRepository;
import com.nthn.tourflowbackend.modules.content.service.FeedbackService;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements feedback operations with ownership and active-tour checks. */
@Slf4j
@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {

  private static final BigDecimal MAX_RATING = new BigDecimal("5.0");

  private final AccountRepository accountRepository;
  private final FeedbackMapper feedbackMapper;
  private final FeedbackRepository feedbackRepository;
  private final TourRepository tourRepository;

  /** {@inheritDoc} */
  @Override
  @Transactional
  public FeedbackResponse createFeedback(
      final FeedbackCreateRequest request, final Integer actorAccountId) {
    final Account actor = requireAccount(actorAccountId);
    final Tour tour = requireActiveTour(request.tourId());
    validateRating(request.rating());
    final FeedbackEntity feedback = feedbackMapper.toEntity(request);
    feedback.setAccount(actor);
    feedback.setTour(tour);
    final Feedback saved = feedbackRepository.save(feedback);
    log.info(
        "Created Feedback id={} tourId={}", saved.getId(), request.tourId());
    return feedbackMapper.toResponse(saved);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void deleteFeedback(
      final Integer id, final Integer actorAccountId, final boolean moderator) {
    final FeedbackEntity feedback = (FeedbackEntity) requireFeedback(id);
    ensureOwnerOrModerator(feedback, actorAccountId, moderator);
    final Account actor = requireAccount(actorAccountId);
    feedback.setDeletedDate(LocalDateTime.now());
    feedback.setDeletedBy(actor);
    feedback.setDeleted(true);
    feedbackRepository.save(feedback);
    log.info("Soft-deleted Feedback id={}", id);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public FeedbackResponse getFeedback(final Integer id) {
    return feedbackMapper.toResponse(requireFeedback(id));
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public Page<FeedbackResponse> getFeedbacks(
      final Integer tourId, final Pageable pageable) {
    requireActiveTour(tourId);
    return feedbackRepository
        .findPageByTourId(tourId, pageable)
        .map(feedbackMapper::toResponse);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public FeedbackResponse updateFeedback(
      final Integer id,
      final FeedbackUpdateRequest request,
      final Integer actorAccountId,
      final boolean moderator) {
    final FeedbackEntity feedback = (FeedbackEntity) requireFeedback(id);
    ensureOwnerOrModerator(feedback, actorAccountId, moderator);
    requireAccount(actorAccountId);
    final Tour tour = requireActiveTour(request.tourId());
    validateRating(request.rating());
    feedbackMapper.updateEntity(request, feedback);
    feedback.setTour(tour);
    final Feedback saved = feedbackRepository.save(feedback);
    log.info("Updated Feedback id={}", id);
    return feedbackMapper.toResponse(saved);
  }

  /** Resolves the account represented by the authenticated principal. */
  private @NonNull Account requireAccount(final Integer id) {
    return accountRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(IamMessageCode.ACCOUNT_NOT_FOUND));
  }

  /** Resolves a tour that accepts feedback. */
  private @NonNull Tour requireActiveTour(final Integer id) {
    final Tour tour =
        tourRepository
            .findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(TourMessageCode.TOUR_NOT_FOUND));
    if (!Boolean.TRUE.equals(tour.getActive())) {
      throw new ResourceNotFoundException(TourMessageCode.TOUR_NOT_FOUND);
    }
    return tour;
  }

  /** Resolves active feedback. */
  private @NonNull Feedback requireFeedback(final Integer id) {
    return feedbackRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                ContentMessageCode.FEEDBACK_NOT_FOUND));
  }

  /** Enforces the owner permission unless the caller is a content moderator. */
  private static void ensureOwnerOrModerator(
      final Feedback feedback,
      final Integer actorAccountId,
      final boolean moderator) {
    if (!moderator
        && !Objects.equals(feedback.getAccount().getId(), actorAccountId)) {
      throw new ForbiddenOperationException(
          ContentMessageCode.NOT_CONTENT_OWNER);
    }
  }

  /** Rejects ratings outside the supported zero-to-five range. */
  private static void validateRating(final BigDecimal rating) {
    if (null == rating
        || 0 > rating.compareTo(BigDecimal.ZERO)
        || 0 < rating.compareTo(MAX_RATING)) {
      throw new BusinessException(ContentMessageCode.INVALID_RATING);
    }
  }
}
