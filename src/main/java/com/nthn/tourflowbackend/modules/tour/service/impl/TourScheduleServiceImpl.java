package com.nthn.tourflowbackend.modules.tour.service.impl;

import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourScheduleEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourScheduleMapper;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourSchedule;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourScheduleRepository;
import com.nthn.tourflowbackend.modules.tour.service.TourScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implements schedule operations with day uniqueness and tour-duration checks.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TourScheduleServiceImpl implements TourScheduleService {

  private final TourRepository tourRepository;
  private final TourScheduleMapper tourScheduleMapper;
  private final TourScheduleRepository tourScheduleRepository;

  @Override
  @Transactional
  public TourScheduleResponse createTourSchedule(
      final TourScheduleCreateRequest request) {
    final Tour tour = requireTour(request.tourId());
    validateDay(tour, request.dayNumber());
    if (tourScheduleRepository.existsByTourIdAndDayNumber(
        request.tourId(), request.dayNumber())) {
      throw new ConflictException(TourMessageCode.DUPLICATE_SCHEDULE_DAY);
    }
    final TourScheduleEntity schedule = tourScheduleMapper.toEntity(request);
    schedule.setTour(tour);
    final TourSchedule saved = tourScheduleRepository.save(schedule);
    log.info("Created TourSchedule id={}", saved.getId());
    return tourScheduleMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteTourSchedule(final Integer id) {
    final TourScheduleEntity schedule =
        (TourScheduleEntity) requireTourSchedule(id);
    schedule.setDeleted(true);
    tourScheduleRepository.save(schedule);
    log.info("Soft deleted TourSchedule id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public TourScheduleResponse getTourSchedule(final Integer id) {
    return tourScheduleMapper.toResponse(requireTourSchedule(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<TourScheduleResponse> getTourSchedules(
      final Integer tourId, final Integer dayNumber, final Pageable pageable) {
    log.debug(
        "Searching tour schedules tourId={} page={} size={}",
        tourId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return tourScheduleRepository
        .search(tourId, dayNumber, pageable)
        .map(tourScheduleMapper::toResponse);
  }

  @Override
  @Transactional
  public TourScheduleResponse updateTourSchedule(
      final Integer id, final TourScheduleUpdateRequest request) {
    final TourScheduleEntity schedule =
        (TourScheduleEntity) requireTourSchedule(id);
    final Tour tour = requireTour(request.tourId());
    validateDay(tour, request.dayNumber());
    if (tourScheduleRepository.existsByTourIdAndDayNumberAndIdNot(
        request.tourId(), request.dayNumber(), id)) {
      throw new ConflictException(TourMessageCode.DUPLICATE_SCHEDULE_DAY);
    }
    tourScheduleMapper.updateEntity(request, schedule);
    schedule.setTour(tour);
    final TourSchedule saved = tourScheduleRepository.save(schedule);
    log.info("Updated TourSchedule id={}", saved.getId());
    return tourScheduleMapper.toResponse(saved);
  }

  /** Resolves an active tour or raises its localized not-found error. */
  private Tour requireTour(final Integer id) {
    return tourRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(TourMessageCode.TOUR_NOT_FOUND));
  }

  /** Resolves an active schedule or raises its localized not-found error. */
  private TourSchedule requireTourSchedule(final Integer id) {
    return tourScheduleRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(TourMessageCode.SCHEDULE_NOT_FOUND));
  }

  /**
   * Enforces that a schedule day fits within the referenced tour's duration.
   */
  private static void validateDay(final Tour tour, final Integer dayNumber) {
    if (dayNumber == null
        || dayNumber < 1
        || tour.getDays() == null
        || dayNumber > tour.getDays()) {
      throw new InvalidStateException(
          TourMessageCode.INVALID_DURATION, HttpStatus.BAD_REQUEST);
    }
  }
}
