package com.nthn.tourflowbackend.modules.tour.controller;

import com.nthn.tourflowbackend.modules.tour.dto.TourImageCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for tour-image management. */
public interface TourImageController {

  /**
   * Creates an image belonging to an active tour.
   *
   * @param request validated image fields
   * @return the created image with HTTP 201
   */
  ResponseEntity<TourImageResponse> createTourImage(
      @Valid TourImageCreateRequest request);

  /**
   * Soft deletes an image.
   *
   * @param id image identifier
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteTourImage(Integer id);

  /**
   * Loads an active image by its identifier.
   *
   * @param id image identifier
   * @return the image response with HTTP 200
   */
  TourImageResponse getTourImage(Integer id);

  /**
   * Lists active images, optionally filtered by tour.
   *
   * @param tourId optional parent tour identifier
   * @param pageable requested page and sort order
   * @return a page of image responses with HTTP 200
   */
  Page<TourImageResponse> getTourImages(Integer tourId, Pageable pageable);

  /**
   * Replaces an image's editable fields.
   *
   * @param id image identifier
   * @param request validated replacement fields
   * @return the updated image with HTTP 200
   */
  ResponseEntity<TourImageResponse> updateTourImage(
      Integer id, @Valid TourImageUpdateRequest request);
}
