package com.nthn.tourflowbackend.modules.content.service;

import com.nthn.tourflowbackend.modules.content.dto.NewsImageCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for news images. */
public interface NewsImageService {

  /**
   * Creates an image belonging to an existing article.
   *
   * @param request validated image fields and article identifier
   * @return the newly created image
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the article does not exist
   */
  NewsImageResponse createNewsImage(NewsImageCreateRequest request);

  /**
   * Soft-deletes an image and records the acting account.
   *
   * @param id image identifier
   * @param actorAccountId account performing the deletion
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the image or actor does not exist
   */
  void deleteNewsImage(Integer id, Integer actorAccountId);

  /**
   * Loads an image attached to an active article.
   *
   * @param id image identifier
   * @return the requested image
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the image or its active article does not exist
   */
  NewsImageResponse getNewsImage(Integer id);

  /**
   * Lists images belonging to an active article.
   *
   * @param newsId parent article identifier
   * @param pageable requested page and sort order
   * @return a page of images
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the article does not exist or is inactive
   */
  Page<NewsImageResponse> getNewsImages(Integer newsId, Pageable pageable);

  /**
   * Replaces an image's article, URL, and display order.
   *
   * @param id image identifier
   * @param request validated replacement fields
   * @return the updated image
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the image or requested article does not exist
   */
  NewsImageResponse updateNewsImage(Integer id, NewsImageUpdateRequest request);
}
