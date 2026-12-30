package com.nthn.tourflowbackend.modules.content.service.impl;

import com.nthn.tourflowbackend.common.constant.message.ContentMessageCode;
import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.exception.BusinessException;
import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.content.dto.CommentCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.CommentResponse;
import com.nthn.tourflowbackend.modules.content.dto.CommentUpdateRequest;
import com.nthn.tourflowbackend.modules.content.entity.CommentEntity;
import com.nthn.tourflowbackend.modules.content.mapper.CommentMapper;
import com.nthn.tourflowbackend.modules.content.model.Comment;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.content.repository.CommentRepository;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import com.nthn.tourflowbackend.modules.content.service.CommentService;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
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

/** Implements comment operations with ownership and active-article checks. */
@Slf4j
@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

  private static final BigDecimal MAX_RATING = new BigDecimal("5.0");

  private final AccountRepository accountRepository;
  private final CommentMapper commentMapper;
  private final CommentRepository commentRepository;
  private final NewsRepository newsRepository;

  /** {@inheritDoc} */
  @Override
  @Transactional
  public CommentResponse createComment(
      final CommentCreateRequest request, final Integer actorAccountId) {
    final Account actor = requireAccount(actorAccountId);
    final News news = requireActiveNews(request.newsId());
    validateRating(request.rating());
    final CommentEntity comment = commentMapper.toEntity(request);
    comment.setAccount(actor);
    comment.setNews(news);
    final Comment saved = commentRepository.save(comment);
    log.info(
        "Created Comment id={} newsId={}", saved.getId(), request.newsId());
    return commentMapper.toResponse(saved);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void deleteComment(
      final Integer id, final Integer actorAccountId, final boolean moderator) {
    final CommentEntity comment = (CommentEntity) requireComment(id);
    ensureOwnerOrModerator(comment, actorAccountId, moderator);
    final Account actor = requireAccount(actorAccountId);
    comment.setDeletedDate(LocalDateTime.now());
    comment.setDeletedBy(actor);
    comment.setDeleted(true);
    commentRepository.save(comment);
    log.info("Soft-deleted Comment id={}", id);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public CommentResponse getComment(final Integer id) {
    return commentMapper.toResponse(requireComment(id));
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public Page<CommentResponse> getComments(
      final Integer newsId, final Pageable pageable) {
    requireActiveNews(newsId);
    return commentRepository
        .findPageByNewsId(newsId, pageable)
        .map(commentMapper::toResponse);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public CommentResponse updateComment(
      final Integer id,
      final CommentUpdateRequest request,
      final Integer actorAccountId,
      final boolean moderator) {
    final CommentEntity comment = (CommentEntity) requireComment(id);
    ensureOwnerOrModerator(comment, actorAccountId, moderator);
    requireAccount(actorAccountId);
    final News news = requireActiveNews(request.newsId());
    validateRating(request.rating());
    commentMapper.updateEntity(request, comment);
    comment.setNews(news);
    final Comment saved = commentRepository.save(comment);
    log.info("Updated Comment id={}", id);
    return commentMapper.toResponse(saved);
  }

  /** Resolves the account represented by the authenticated principal. */
  private Account requireAccount(final Integer id) {
    return accountRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(IamMessageCode.ACCOUNT_NOT_FOUND));
  }

  /** Resolves an article that accepts new or updated comments. */
  private @NonNull News requireActiveNews(final Integer id) {
    final News news =
        newsRepository
            .findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    ContentMessageCode.NEWS_NOT_FOUND));
    if (!Boolean.TRUE.equals(news.getActive())) {
      throw new BusinessException(ContentMessageCode.NEWS_INACTIVE);
    }
    return news;
  }

  /** Resolves an active comment. */
  private @NonNull Comment requireComment(final Integer id) {
    return commentRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                ContentMessageCode.COMMENT_NOT_FOUND));
  }

  /** Enforces the owner permission unless the caller is a content moderator. */
  private static void ensureOwnerOrModerator(
      final Comment comment,
      final Integer actorAccountId,
      final boolean moderator) {
    if (!moderator
        && !Objects.equals(comment.getAccount().getId(), actorAccountId)) {
      throw new ForbiddenOperationException(
          ContentMessageCode.NOT_CONTENT_OWNER);
    }
  }

  /** Rejects ratings outside the supported zero-to-five range. */
  private static void validateRating(final BigDecimal rating) {
    if (null != rating
        && (0 > rating.compareTo(BigDecimal.ZERO)
            || 0 < rating.compareTo(MAX_RATING))) {
      throw new BusinessException(ContentMessageCode.INVALID_RATING);
    }
  }
}
