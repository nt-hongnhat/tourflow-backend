package com.nthn.tourflowbackend.modules.tour.service.impl;

import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourImageEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourImageMapper;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourImage;
import com.nthn.tourflowbackend.modules.tour.repository.TourImageRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import com.nthn.tourflowbackend.modules.tour.service.TourImageService;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements tour-image operations and validates active tour ownership. */
@Slf4j
@Service
@RequiredArgsConstructor
public class TourImageServiceImpl implements TourImageService {

  private final TourImageMapper tourImageMapper;
  private final TourImageRepository tourImageRepository;
  private final TourRepository tourRepository;

  @Override
  @Transactional
  public TourImageResponse createTourImage(
      final TourImageCreateRequest request) {
    final Tour tour = requireTour(request.tourId());
    validateSortOrder(request.tourId(), request.sortOrder(), null);
    final TourImageEntity image = tourImageMapper.toEntity(request);
    image.setTour(tour);
    final TourImage saved = tourImageRepository.save(image);
    log.info("Created TourImage id={}", saved.getId());
    return tourImageMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteTourImage(final Integer id) {
    final TourImageEntity image = (TourImageEntity) requireTourImage(id);
    image.setDeleted(true);
    tourImageRepository.save(image);
    log.info("Soft deleted TourImage id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public TourImageResponse getTourImage(final Integer id) {
    return tourImageMapper.toResponse(requireTourImage(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<TourImageResponse> getTourImages(
      final Integer tourId, final Pageable pageable) {
    log.debug(
        "Searching tour images tourId={} page={} size={}",
        tourId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return tourImageRepository
        .search(tourId, pageable)
        .map(tourImageMapper::toResponse);
  }

  @Override
  @Transactional
  public TourImageResponse updateTourImage(
      final Integer id, final TourImageUpdateRequest request) {
    final TourImageEntity image = (TourImageEntity) requireTourImage(id);
    final Tour tour = requireTour(request.tourId());
    validateSortOrder(request.tourId(), request.sortOrder(), id);
    tourImageMapper.updateEntity(request, image);
    image.setTour(tour);
    final TourImage saved = tourImageRepository.save(image);
    log.info("Updated TourImage id={}", saved.getId());
    return tourImageMapper.toResponse(saved);
  }

  /** Resolves an active tour or raises its localized not-found error. */
  private Tour requireTour(final Integer id) {
    return tourRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(TourMessageCode.TOUR_NOT_FOUND));
  }

  /** Resolves an active image or raises its localized not-found error. */
  private TourImage requireTourImage(final Integer id) {
    return tourImageRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                TourMessageCode.TOUR_IMAGE_NOT_FOUND));
  }

  /** Enforces unique non-null display order values per tour. */
  private void validateSortOrder(
      final Integer tourId, final Integer sortOrder, final Integer currentId) {
    if (Objects.isNull(sortOrder)) {
      return;
    }
    final boolean duplicate =
        Objects.isNull(currentId)
            ? tourImageRepository.existsByTourIdAndSortOrder(tourId, sortOrder)
            : tourImageRepository.existsByTourIdAndSortOrderAndIdNot(
                tourId, sortOrder, currentId);
    if (duplicate) {
      throw new ConflictException(TourMessageCode.DUPLICATE_IMAGE_ORDER);
    }
  }
}
