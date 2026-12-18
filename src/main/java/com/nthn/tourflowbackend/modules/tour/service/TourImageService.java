package com.nthn.tourflowbackend.modules.tour.service;

import com.nthn.tourflowbackend.modules.tour.dto.TourImageCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for tour images. */
public interface TourImageService {

  /**
   * Creates an image belonging to an active tour.
   *
   * @param request validated image fields and tour identifier
   * @return the created image response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if its
   *     non-null sort order is already used in that tour
   */
  TourImageResponse createTourImage(TourImageCreateRequest request);

  /**
   * Soft deletes an active tour image.
   *
   * @param id image identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the image does not exist
   */
  void deleteTourImage(Integer id);

  /**
   * Loads an active tour image.
   *
   * @param id image identifier
   * @return the image response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the image is missing or soft deleted
   */
  TourImageResponse getTourImage(Integer id);

  /**
   * Searches active images by optional tour identifier.
   *
   * @param tourId optional parent tour identifier
   * @param pageable requested page and sort order
   * @return the requested page of image responses
   */
  Page<TourImageResponse> getTourImages(Integer tourId, Pageable pageable);

  /**
   * Updates an image and validates its active tour and optional sort order.
   *
   * @param id image identifier
   * @param request validated replacement fields
   * @return the updated image response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the image or tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if its
   *     non-null sort order is used by another image in the tour
   */
  TourImageResponse updateTourImage(Integer id, TourImageUpdateRequest request);
}
