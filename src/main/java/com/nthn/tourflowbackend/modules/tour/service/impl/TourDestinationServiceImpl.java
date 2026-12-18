package com.nthn.tourflowbackend.modules.tour.service.impl;

import com.nthn.tourflowbackend.common.constant.message.LocationMessageCode;
import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourDestinationMapper;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourDestination;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import com.nthn.tourflowbackend.modules.tour.repository.TourDestinationRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import com.nthn.tourflowbackend.modules.tour.service.TourDestinationService;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements the tour-to-place association with immutable composite keys. */
@Slf4j
@Service
@RequiredArgsConstructor
public class TourDestinationServiceImpl implements TourDestinationService {

  private final PlaceRepository placeRepository;
  private final TourDestinationMapper tourDestinationMapper;
  private final TourDestinationRepository tourDestinationRepository;
  private final TourRepository tourRepository;

  @Override
  @Transactional
  public TourDestinationResponse createTourDestination(
      final TourDestinationCreateRequest request) {
    final TourDestinationId id =
        new TourDestinationId(request.tourId(), request.placeId());
    final Tour tour = requireTour(request.tourId());
    final Place place = requirePlace(request.placeId());
    if (tourDestinationRepository.existsByIdIncludingDeleted(id)) {
      throw new ConflictException(TourMessageCode.TOUR_DESTINATION_CONFLICT);
    }
    validateVisitOrder(request.tourId(), request.visitOrder(), null);
    final TourDestinationEntity destination =
        tourDestinationMapper.toEntity(request);
    destination.setTour(tour);
    destination.setPlace(place);
    final TourDestination saved = tourDestinationRepository.save(destination);
    log.info(
        "Created TourDestination tourId={} placeId={}",
        request.tourId(),
        request.placeId());
    return tourDestinationMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteTourDestination(final TourDestinationId id) {
    final TourDestinationEntity destination =
        (TourDestinationEntity) requireTourDestination(id);
    destination.setDeleted(true);
    tourDestinationRepository.save(destination);
    log.info(
        "Soft deleted TourDestination tourId={} placeId={}",
        id.tourId(),
        id.placeId());
  }

  @Override
  @Transactional(readOnly = true)
  public TourDestinationResponse getTourDestination(
      final TourDestinationId id) {
    return tourDestinationMapper.toResponse(requireTourDestination(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<TourDestinationResponse> getTourDestinations(
      final Integer tourId, final Integer placeId, final Pageable pageable) {
    log.debug(
        "Searching tour destinations tourId={} placeId={} page={} size={}",
        tourId,
        placeId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return tourDestinationRepository
        .search(tourId, placeId, normalizeCompositeSort(pageable))
        .map(tourDestinationMapper::toResponse);
  }

  @Override
  @Transactional
  public TourDestinationResponse updateTourDestination(
      final TourDestinationId id, final TourDestinationUpdateRequest request) {
    final TourDestinationEntity destination =
        (TourDestinationEntity) requireTourDestination(id);
    if (!Objects.equals(id.tourId(), request.tourId())
        || !Objects.equals(id.placeId(), request.placeId())) {
      throw new InvalidStateException(
          TourMessageCode.DESTINATION_KEY_IMMUTABLE);
    }
    requireTour(id.tourId());
    requirePlace(id.placeId());
    validateVisitOrder(id.tourId(), request.visitOrder(), id);
    tourDestinationMapper.updateEntity(request, destination);
    final TourDestination saved = tourDestinationRepository.save(destination);
    log.info(
        "Updated TourDestination tourId={} placeId={}",
        id.tourId(),
        id.placeId());
    return tourDestinationMapper.toResponse(saved);
  }

  /**
   * Resolves an active place through its owning module's repository contract.
   */
  private Place requirePlace(final Integer id) {
    return placeRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(LocationMessageCode.PLACE_NOT_FOUND));
  }

  /** Resolves an active tour. */
  private Tour requireTour(final Integer id) {
    return tourRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(TourMessageCode.TOUR_NOT_FOUND));
  }

  /** Resolves an active destination or raises its localized not-found error. */
  private TourDestination requireTourDestination(final TourDestinationId id) {
    return tourDestinationRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                TourMessageCode.TOUR_DESTINATION_NOT_FOUND));
  }

  /** Rejects duplicate non-null visit order values within a tour. */
  private void validateVisitOrder(
      final Integer tourId,
      final Integer visitOrder,
      final TourDestinationId currentId) {
    if (Objects.isNull(visitOrder)) {
      return;
    }
    final boolean duplicate =
        Objects.isNull(currentId)
            ? tourDestinationRepository.existsByTourIdAndVisitOrder(
                tourId, visitOrder)
            : tourDestinationRepository.existsByTourIdAndVisitOrderAndIdNot(
                tourId, visitOrder, currentId);
    if (duplicate) {
      throw new ConflictException(TourMessageCode.DUPLICATE_DESTINATION_ORDER);
    }
  }

  /** Maps the controller's default {@code id} sort to embedded key fields. */
  private static Pageable normalizeCompositeSort(final Pageable pageable) {
    final List<Sort.Order> orders = new ArrayList<>();
    for (final Sort.Order order : pageable.getSort()) {
      if ("id".equals(order.getProperty())) {
        orders.add(order.withProperty("id.tourId"));
        orders.add(order.withProperty("id.placeId"));
      } else {
        orders.add(order);
      }
    }
    return PageRequest.of(
        pageable.getPageNumber(),
        pageable.getPageSize(),
        orders.isEmpty() ? Sort.unsorted() : Sort.by(orders));
  }
}
