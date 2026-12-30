package com.nthn.tourflowbackend.modules.content.controller;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for news-image management and catalog reads. */
public interface NewsImageController {

  /**
   * Creates an image after validating its parent article.
   *
   * @param request validated image fields and article identifier
   * @return the created image with HTTP 201
   */
  ResponseEntity<NewsImageResponse> createNewsImage(
      @Valid NewsImageCreateRequest request);

  /**
   * Soft-deletes an image and records the acting account.
   *
   * @param id image identifier
   * @param principal authenticated account performing the deletion
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteNewsImage(Integer id, AccountPrincipal principal);

  /**
   * Loads an image belonging to an active article.
   *
   * @param id image identifier
   * @return the requested image
   */
  NewsImageResponse getNewsImage(Integer id);

  /**
   * Lists images belonging to the requested active article.
   *
   * @param newsId parent article identifier
   * @param pageable requested page and sort order
   * @return the requested page of images
   */
  Page<NewsImageResponse> getNewsImages(Integer newsId, Pageable pageable);

  /**
   * Replaces an image's editable fields.
   *
   * @param id image identifier
   * @param request validated replacement fields
   * @return the updated image with HTTP 200
   */
  ResponseEntity<NewsImageResponse> updateNewsImage(
      Integer id, @Valid NewsImageUpdateRequest request);
}
