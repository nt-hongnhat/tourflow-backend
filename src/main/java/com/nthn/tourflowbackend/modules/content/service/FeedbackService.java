package com.nthn.tourflowbackend.modules.content.service;

import com.nthn.tourflowbackend.modules.content.dto.FeedbackCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackResponse;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for tour feedback. */
public interface FeedbackService {

  /**
   * Creates feedback for the authenticated account on an active tour.
   *
   * @param request validated feedback fields and tour identifier
   * @param actorAccountId authenticated account identifier
   * @return the newly created feedback
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the account or tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.BusinessException if the
   *     rating is invalid
   */
  FeedbackResponse createFeedback(
      FeedbackCreateRequest request, Integer actorAccountId);

  /**
   * Soft-deletes feedback after checking ownership or moderator authority; the
   * entity listener populates deletion audit metadata.
   *
   * @param id feedback identifier
   * @param actorAccountId authenticated account identifier
   * @param moderator whether the caller has the moderation permission
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the feedback or account does not exist
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the caller is neither the owner nor a moderator
   */
  void deleteFeedback(Integer id, Integer actorAccountId, boolean moderator);

  /**
   * Loads feedback by identifier.
   *
   * @param id feedback identifier
   * @return the requested feedback
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the feedback does not exist or is soft-deleted
   */
  FeedbackResponse getFeedback(Integer id);

  /**
   * Lists feedback for an active tour in creation-date order.
   *
   * @param tourId parent tour identifier
   * @param pageable requested page and sort order
   * @return a page of feedback
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the tour does not exist or is inactive
   */
  Page<FeedbackResponse> getFeedbacks(Integer tourId, Pageable pageable);

  /**
   * Updates feedback after checking ownership or moderator authority.
   *
   * @param id feedback identifier
   * @param request validated replacement fields
   * @param actorAccountId authenticated account identifier
   * @param moderator whether the caller has the moderation permission
   * @return the updated feedback
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the feedback, account, or requested tour does not exist
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the caller is neither the owner nor a moderator
   */
  FeedbackResponse updateFeedback(
      Integer id,
      FeedbackUpdateRequest request,
      Integer actorAccountId,
      boolean moderator);
}
