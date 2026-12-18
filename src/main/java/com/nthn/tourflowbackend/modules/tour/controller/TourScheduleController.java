package com.nthn.tourflowbackend.modules.tour.controller;

import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for per-day tour schedules. */
public interface TourScheduleController {

  /**
   * Creates a schedule day for an active tour.
   *
   * @param request validated schedule fields
   * @return the created schedule with HTTP 201
   */
  ResponseEntity<TourScheduleResponse> createTourSchedule(
      @Valid TourScheduleCreateRequest request);

  /**
   * Soft deletes a schedule.
   *
   * @param id schedule identifier
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteTourSchedule(Integer id);

  /**
   * Loads an active schedule by its identifier.
   *
   * @param id schedule identifier
   * @return the schedule response with HTTP 200
   */
  TourScheduleResponse getTourSchedule(Integer id);

  /**
   * Lists active schedule days matching optional tour and day filters.
   *
   * @param tourId optional parent tour identifier
   * @param dayNumber optional tour day number
   * @param pageable requested page and sort order
   * @return a page of schedule responses with HTTP 200
   */
  Page<TourScheduleResponse> getTourSchedules(
      Integer tourId, Integer dayNumber, Pageable pageable);

  /**
   * Replaces a schedule's editable fields.
   *
   * @param id schedule identifier
   * @param request validated replacement fields
   * @return the updated schedule with HTTP 200
   */
  ResponseEntity<TourScheduleResponse> updateTourSchedule(
      Integer id, @Valid TourScheduleUpdateRequest request);
}
