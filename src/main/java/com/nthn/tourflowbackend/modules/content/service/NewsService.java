package com.nthn.tourflowbackend.modules.content.service;

import com.nthn.tourflowbackend.modules.content.dto.NewsCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for news articles. */
public interface NewsService {

  /**
   * Creates a news article and validates its optional tour-group reference.
   *
   * @param request validated article fields
   * @return the newly created article
   */
  NewsResponse createNews(NewsCreateRequest request);

  /**
   * Soft-deletes an article after verifying that it has no active child
   * content.
   *
   * @param id article identifier
   * @param actorAccountId account performing the deletion
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the article or actor does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active comments or images still reference the article
   */
  void deleteNews(Integer id, Integer actorAccountId);

  /**
   * Loads an active article for public display.
   *
   * @param id article identifier
   * @return the requested article
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the article is missing, soft-deleted, or inactive
   */
  NewsResponse getNews(Integer id);

  /**
   * Searches active articles with optional tour-group and title filters.
   *
   * @param tourGroupId optional tour-group identifier
   * @param title optional case-insensitive title fragment
   * @param pageable requested page and sort order
   * @return a page of active articles
   */
  Page<NewsResponse> getNews(
      Integer tourGroupId, String title, Pageable pageable);

  /**
   * Replaces the editable fields of an article while preserving its counters.
   *
   * @param id article identifier
   * @param request validated replacement fields
   * @return the updated article
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the article or requested tour group does not exist
   */
  NewsResponse updateNews(Integer id, NewsUpdateRequest request);
}
