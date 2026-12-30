package com.nthn.tourflowbackend.modules.content.service.impl;

import com.nthn.tourflowbackend.common.constant.message.ContentMessageCode;
import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageUpdateRequest;
import com.nthn.tourflowbackend.modules.content.entity.NewsImageEntity;
import com.nthn.tourflowbackend.modules.content.mapper.NewsImageMapper;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.content.model.NewsImage;
import com.nthn.tourflowbackend.modules.content.repository.NewsImageRepository;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import com.nthn.tourflowbackend.modules.content.service.NewsImageService;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements news-image operations and validates active article visibility. */
@Slf4j
@Service
@RequiredArgsConstructor
public class NewsImageServiceImpl implements NewsImageService {

  private final AccountRepository accountRepository;
  private final NewsImageMapper newsImageMapper;
  private final NewsImageRepository newsImageRepository;
  private final NewsRepository newsRepository;

  /** {@inheritDoc} */
  @Override
  @Transactional
  public NewsImageResponse createNewsImage(
      final NewsImageCreateRequest request) {
    final NewsImageEntity image = newsImageMapper.toEntity(request);
    image.setNews(requireNews(request.newsId()));
    final NewsImage saved = newsImageRepository.save(image);
    log.info(
        "Created NewsImage id={} newsId={}", saved.getId(), request.newsId());
    return newsImageMapper.toResponse(saved);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void deleteNewsImage(final Integer id, final Integer actorAccountId) {
    final NewsImageEntity image = (NewsImageEntity) requireNewsImage(id);
    final Account actor =
        accountRepository
            .findById(actorAccountId)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    IamMessageCode.ACCOUNT_NOT_FOUND));
    image.setDeletedDate(LocalDateTime.now());
    image.setDeletedBy(actor);
    image.setDeleted(true);
    newsImageRepository.save(image);
    log.info("Soft-deleted NewsImage id={}", id);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public NewsImageResponse getNewsImage(final Integer id) {
    final NewsImage image = requireNewsImage(id);
    requireActiveNews(image.getNews().getId());
    return newsImageMapper.toResponse(image);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public Page<NewsImageResponse> getNewsImages(
      final Integer newsId, final Pageable pageable) {
    requireActiveNews(newsId);
    return newsImageRepository
        .findPageByNewsId(newsId, pageable)
        .map(newsImageMapper::toResponse);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public NewsImageResponse updateNewsImage(
      final Integer id, final NewsImageUpdateRequest request) {
    final NewsImageEntity image = (NewsImageEntity) requireNewsImage(id);
    newsImageMapper.updateEntity(request, image);
    image.setNews(requireNews(request.newsId()));
    final NewsImage saved = newsImageRepository.save(image);
    log.info("Updated NewsImage id={}", id);
    return newsImageMapper.toResponse(saved);
  }

  /** Resolves a publicly visible article for image reads. */
  private @NonNull News requireActiveNews(final Integer id) {
    final News news = requireNews(id);
    if (!Boolean.TRUE.equals(news.getActive())) {
      throw new ResourceNotFoundException(ContentMessageCode.NEWS_NOT_FOUND);
    }
    return news;
  }

  /** Resolves an article regardless of its publication state. */
  private @NonNull News requireNews(final Integer id) {
    return newsRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(ContentMessageCode.NEWS_NOT_FOUND));
  }

  /** Resolves an active news image. */
  private @NonNull NewsImage requireNewsImage(final Integer id) {
    return newsImageRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                ContentMessageCode.NEWS_IMAGE_NOT_FOUND));
  }
}
