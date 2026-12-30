package com.nthn.tourflowbackend.modules.content.controller;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.content.dto.CommentCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.CommentResponse;
import com.nthn.tourflowbackend.modules.content.dto.CommentUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

/** Defines the HTTP contract for news comment operations. */
public interface CommentController {

  /**
   * Creates a comment for the authenticated account on an active article.
   *
   * @param request validated comment fields
   * @param principal authenticated account that owns the new comment
   * @return the created comment with HTTP 201
   */
  ResponseEntity<CommentResponse> createComment(
      @Valid CommentCreateRequest request, AccountPrincipal principal);

  /**
   * Soft-deletes an owned comment or any comment when the caller can moderate.
   *
   * @param id comment identifier
   * @param principal authenticated account performing the deletion
   * @param authentication authorities used to determine moderation access
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteComment(
      Integer id, AccountPrincipal principal, Authentication authentication);

  /**
   * Loads a comment by identifier.
   *
   * @param id comment identifier
   * @return the requested comment
   */
  CommentResponse getComment(Integer id);

  /**
   * Lists comments for an active news article.
   *
   * @param newsId parent article identifier
   * @param pageable requested page and sort order
   * @return the requested page of comments
   */
  Page<CommentResponse> getComments(Integer newsId, Pageable pageable);

  /**
   * Updates an owned comment or any comment when the caller can moderate.
   *
   * @param id comment identifier
   * @param principal authenticated account performing the update
   * @param authentication authorities used to determine moderation access
   * @param request validated replacement fields
   * @return the updated comment with HTTP 200
   */
  ResponseEntity<CommentResponse> updateComment(
      Integer id,
      AccountPrincipal principal,
      Authentication authentication,
      @Valid CommentUpdateRequest request);
}
