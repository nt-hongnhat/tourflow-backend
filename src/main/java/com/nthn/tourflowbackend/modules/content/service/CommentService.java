package com.nthn.tourflowbackend.modules.content.service;

import com.nthn.tourflowbackend.modules.content.dto.CommentCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.CommentResponse;
import com.nthn.tourflowbackend.modules.content.dto.CommentUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for news comments. */
public interface CommentService {

  /**
   * Creates a comment for the authenticated account on an active article.
   *
   * @param request validated comment fields and article identifier
   * @param actorAccountId authenticated account identifier
   * @return the newly created comment
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the account or article does not exist
   * @throws com.nthn.tourflowbackend.common.exception.BusinessException if the
   *     article is inactive or the rating is invalid
   */
  CommentResponse createComment(
      CommentCreateRequest request, Integer actorAccountId);

  /**
   * Soft-deletes a comment after checking ownership or moderator authority; the
   * entity listener populates deletion audit metadata.
   *
   * @param id comment identifier
   * @param actorAccountId authenticated account identifier
   * @param moderator whether the caller has the moderation permission
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the comment or account does not exist
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the caller is neither the owner nor a moderator
   */
  void deleteComment(Integer id, Integer actorAccountId, boolean moderator);

  /**
   * Loads a comment by identifier.
   *
   * @param id comment identifier
   * @return the requested comment
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the comment does not exist or is soft-deleted
   */
  CommentResponse getComment(Integer id);

  /**
   * Lists comments on an active article in creation-date order.
   *
   * @param newsId parent article identifier
   * @param pageable requested page and sort order
   * @return a page of comments
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the article does not exist or is inactive
   */
  Page<CommentResponse> getComments(Integer newsId, Pageable pageable);

  /**
   * Updates a comment after checking ownership or moderator authority.
   *
   * @param id comment identifier
   * @param request validated replacement fields
   * @param actorAccountId authenticated account identifier
   * @param moderator whether the caller has the moderation permission
   * @return the updated comment
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the comment, account, or requested article does not exist
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the caller is neither the owner nor a moderator
   */
  CommentResponse updateComment(
      Integer id,
      CommentUpdateRequest request,
      Integer actorAccountId,
      boolean moderator);
}
