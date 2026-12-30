package com.nthn.tourflowbackend.modules.content.service.impl;

import com.nthn.tourflowbackend.common.constant.message.ContentMessageCode;
import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.content.dto.NewsCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsUpdateRequest;
import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import com.nthn.tourflowbackend.modules.content.mapper.NewsMapper;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.content.repository.CommentRepository;
import com.nthn.tourflowbackend.modules.content.repository.NewsImageRepository;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import com.nthn.tourflowbackend.modules.content.service.NewsService;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implements article operations, active-child safeguards, and soft deletion.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

  private final AccountRepository accountRepository;
  private final CommentRepository commentRepository;
  private final NewsImageRepository newsImageRepository;
  private final NewsMapper newsMapper;
  private final NewsRepository newsRepository;
  private final TourGroupRepository tourGroupRepository;

  /** {@inheritDoc} */
  @Override
  @Transactional
  public NewsResponse createNews(final NewsCreateRequest request) {
    final NewsEntity news = newsMapper.toEntity(request);
    if (request.tourGroupId() != null) {
      news.setTourGroup(requireTourGroup(request.tourGroupId()));
    }
    final News saved = newsRepository.save(news);
    log.info("Created News id={}", saved.getId());
    return newsMapper.toResponse(saved);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void deleteNews(final Integer id, final Integer actorAccountId) {
    final NewsEntity news = (NewsEntity) requireNews(id);
    if (commentRepository.existsByNewsId(id)
        || newsImageRepository.existsByNewsId(id)) {
      throw new ConflictException(ContentMessageCode.NEWS_HAS_ACTIVE_CONTENT);
    }
    final Account actor = requireAccount(actorAccountId);
    markDeleted(news, actor);
    newsRepository.save(news);
    log.info("Soft-deleted News id={}", id);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public NewsResponse getNews(final Integer id) {
    final News news = requireNews(id);
    if (!Boolean.TRUE.equals(news.getActive())) {
      throw new ResourceNotFoundException(ContentMessageCode.NEWS_NOT_FOUND);
    }
    return newsMapper.toResponse(news);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public Page<NewsResponse> getNews(
      final Integer tourGroupId, final String title, final Pageable pageable) {
    if (tourGroupId != null) {
      requireTourGroup(tourGroupId);
    }
    final String normalizedTitle =
        title == null || title.isBlank() ? null : title.trim();
    return newsRepository
        .searchActive(tourGroupId, normalizedTitle, pageable)
        .map(newsMapper::toResponse);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public NewsResponse updateNews(
      final Integer id, final NewsUpdateRequest request) {
    final NewsEntity news = (NewsEntity) requireNews(id);
    newsMapper.updateEntity(request, news);
    news.setTourGroup(
        request.tourGroupId() == null
            ? null
            : requireTourGroup(request.tourGroupId()));
    final News saved = newsRepository.save(news);
    log.info("Updated News id={}", id);
    return newsMapper.toResponse(saved);
  }

  /** Resolves the active account that performed a soft-delete operation. */
  private Account requireAccount(final Integer id) {
    return accountRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(IamMessageCode.ACCOUNT_NOT_FOUND));
  }

  /** Resolves an active article, including articles not publicly displayed. */
  private News requireNews(final Integer id) {
    return newsRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(ContentMessageCode.NEWS_NOT_FOUND));
  }

  /** Resolves an active tour group through its public repository contract. */
  private TourGroup requireTourGroup(final Integer id) {
    return tourGroupRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                TourMessageCode.TOUR_GROUP_NOT_FOUND));
  }

  /** Records deletion metadata and marks the managed entity for persistence. */
  private static void markDeleted(final NewsEntity news, final Account actor) {
    news.setDeletedDate(LocalDateTime.now());
    news.setDeletedBy(actor);
    news.setDeleted(true);
  }
}
