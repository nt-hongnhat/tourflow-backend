package com.nthn.tourflowbackend.modules.content.controller;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackResponse;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

/** Defines the HTTP contract for tour feedback operations. */
public interface FeedbackController {

  /**
   * Creates feedback for the authenticated account on an active tour.
   *
   * @param request validated feedback fields
   * @param principal authenticated account that owns the new feedback
   * @return the created feedback with HTTP 201
   */
  ResponseEntity<FeedbackResponse> createFeedback(
      @Valid FeedbackCreateRequest request, AccountPrincipal principal);

  /**
   * Soft-deletes owned feedback or any feedback when the caller can moderate.
   *
   * @param id feedback identifier
   * @param principal authenticated account performing the deletion
   * @param authentication authorities used to determine moderation access
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteFeedback(
      Integer id, AccountPrincipal principal, Authentication authentication);

  /**
   * Loads feedback by identifier.
   *
   * @param id feedback identifier
   * @return the requested feedback
   */
  FeedbackResponse getFeedback(Integer id);

  /**
   * Lists feedback for an active tour.
   *
   * @param tourId parent tour identifier
   * @param pageable requested page and sort order
   * @return the requested page of feedback
   */
  Page<FeedbackResponse> getFeedbacks(Integer tourId, Pageable pageable);

  /**
   * Updates owned feedback or any feedback when the caller can moderate.
   *
   * @param id feedback identifier
   * @param principal authenticated account performing the update
   * @param authentication authorities used to determine moderation access
   * @param request validated replacement fields
   * @return the updated feedback with HTTP 200
   */
  ResponseEntity<FeedbackResponse> updateFeedback(
      Integer id,
      AccountPrincipal principal,
      Authentication authentication,
      @Valid FeedbackUpdateRequest request);
}
