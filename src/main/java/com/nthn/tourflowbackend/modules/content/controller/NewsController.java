package com.nthn.tourflowbackend.modules.content.controller;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.content.dto.NewsCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for news article management and catalog reads. */
public interface NewsController {

  /**
   * Creates an article after validating its optional tour-group reference.
   *
   * @param request validated article fields
   * @return the created article with HTTP 201
   */
  ResponseEntity<NewsResponse> createNews(@Valid NewsCreateRequest request);

  /**
   * Soft-deletes an article when it has no active comments or images.
   *
   * @param id article identifier
   * @param principal authenticated account performing the deletion
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteNews(Integer id, AccountPrincipal principal);

  /**
   * Loads a publicly active article.
   *
   * @param id article identifier
   * @return the requested article
   */
  NewsResponse getNews(Integer id);

  /**
   * Searches publicly active articles using optional filters.
   *
   * @param tourGroupId optional tour-group identifier
   * @param title optional title fragment
   * @param pageable requested page and sort order
   * @return the requested page of articles
   */
  Page<NewsResponse> getNews(
      Integer tourGroupId, String title, Pageable pageable);

  /**
   * Replaces an article's editable fields while preserving its counters.
   *
   * @param id article identifier
   * @param request validated replacement fields
   * @return the updated article with HTTP 200
   */
  ResponseEntity<NewsResponse> updateNews(
      Integer id, @Valid NewsUpdateRequest request);
}
