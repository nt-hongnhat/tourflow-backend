package com.nthn.tourflowbackend.modules.tour.service.impl;

import com.nthn.tourflowbackend.common.constant.message.LocationMessageCode;
import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.content.repository.FeedbackRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import com.nthn.tourflowbackend.modules.tour.dto.TourCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourMapper;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import com.nthn.tourflowbackend.modules.tour.repository.TourDestinationRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourImageRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourScheduleRepository;
import com.nthn.tourflowbackend.modules.tour.service.TourService;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implements tour lifecycle operations and validates cross-module references.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TourServiceImpl implements TourService {

  private final FeedbackRepository feedbackRepository;
  private final PlaceRepository placeRepository;
  private final TourDepartureRepository tourDepartureRepository;
  private final TourDestinationRepository tourDestinationRepository;
  private final TourGroupRepository tourGroupRepository;
  private final TourImageRepository tourImageRepository;
  private final TourMapper tourMapper;
  private final TourRepository tourRepository;
  private final TourScheduleRepository tourScheduleRepository;

  @Override
  @Transactional
  public TourResponse createTour(final TourCreateRequest request) {
    validateDuration(request.days(), request.nights());
    final TourEntity tour = tourMapper.toEntity(request);
    applyReferences(
        tour,
        request.tourGroupId(),
        request.departurePlaceId(),
        request.destinationPlaceId());
    final Tour saved = tourRepository.save(tour);
    log.info("Created Tour id={}", saved.getId());
    return tourMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteTour(final Integer id) {
    final TourEntity tour = (TourEntity) requireTour(id);
    if (!tourDestinationRepository
            .findAllByTourIdOrderByVisitOrder(id)
            .isEmpty()
        || !tourImageRepository.findAllByTourIdOrderBySortOrder(id).isEmpty()
        || !tourScheduleRepository.findAllByTourIdOrderByDayNumber(id).isEmpty()
        || !tourDepartureRepository.findAllByTourId(id).isEmpty()
        || !feedbackRepository
            .findAllByTourIdOrderByCreatedDateDesc(id)
            .isEmpty()) {
      throw new ConflictException(TourMessageCode.TOUR_IN_USE);
    }
    tour.setDeleted(true);
    tourRepository.save(tour);
    log.info("Soft deleted Tour id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public TourResponse getTour(final Integer id) {
    return tourMapper.toResponse(requireTour(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<TourResponse> getTours(
      final Integer tourGroupId,
      final Integer departurePlaceId,
      final Integer destinationPlaceId,
      final String name,
      final Boolean active,
      final Pageable pageable) {
    log.debug(
        "Searching tours groupId={} page={} size={}",
        tourGroupId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return tourRepository
        .search(
            tourGroupId,
            departurePlaceId,
            destinationPlaceId,
            normalizeFilter(name),
            active,
            pageable)
        .map(tourMapper::toResponse);
  }

  @Override
  @Transactional
  public TourResponse updateTour(
      final Integer id, final TourUpdateRequest request) {
    validateDuration(request.days(), request.nights());
    final TourEntity tour = (TourEntity) requireTour(id);
    tourMapper.updateEntity(request, tour);
    applyReferences(
        tour,
        request.tourGroupId(),
        request.departurePlaceId(),
        request.destinationPlaceId());
    final Tour saved = tourRepository.save(tour);
    log.info("Updated Tour id={}", saved.getId());
    return tourMapper.toResponse(saved);
  }

  /**
   * Sets only references resolved through the owning modules' public contracts.
   */
  private void applyReferences(
      final TourEntity tour,
      final Integer tourGroupId,
      final Integer departurePlaceId,
      final Integer destinationPlaceId) {
    final TourGroup group =
        tourGroupRepository
            .findById(tourGroupId)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    TourMessageCode.TOUR_GROUP_NOT_FOUND));
    tour.setTourGroup(group);
    tour.setDeparturePlace(requirePlace(departurePlaceId));
    tour.setDestinationPlace(requirePlace(destinationPlaceId));
  }

  /**
   * Resolves an optional active place without exposing its persistence entity.
   */
  private Place requirePlace(final Integer placeId) {
    if (Objects.isNull(placeId)) {
      return null;
    }
    return placeRepository
        .findById(placeId)
        .orElseThrow(() ->
            new ResourceNotFoundException(LocationMessageCode.PLACE_NOT_FOUND));
  }

  /** Resolves an active tour or raises its localized not-found error. */
  private Tour requireTour(final Integer id) {
    return tourRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(TourMessageCode.TOUR_NOT_FOUND));
  }

  /** Converts a blank optional search value to {@code null}. */
  private static String normalizeFilter(final String value) {
    return Objects.isNull(value) || value.isBlank() ? null : value.strip();
  }

  /** Rejects impossible tour duration combinations before persistence. */
  private static void validateDuration(
      final Integer days, final Integer nights) {
    if (Objects.isNull(days)
        || Objects.isNull(nights)
        || days < 1
        || nights < 0
        || nights > days) {
      throw new InvalidStateException(
          TourMessageCode.INVALID_DURATION, HttpStatus.BAD_REQUEST);
    }
  }
}
