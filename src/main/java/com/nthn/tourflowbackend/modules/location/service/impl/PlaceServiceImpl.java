package com.nthn.tourflowbackend.modules.location.service.impl;

import com.nthn.tourflowbackend.common.constant.message.LocationMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.location.dto.PlaceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.PlaceResponse;
import com.nthn.tourflowbackend.modules.location.dto.PlaceUpdateRequest;
import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.mapper.PlaceMapper;
import com.nthn.tourflowbackend.modules.location.model.District;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.location.repository.DistrictRepository;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import com.nthn.tourflowbackend.modules.location.service.PlaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements place operations and validates their district association. */
@Slf4j
@Service
@RequiredArgsConstructor
public class PlaceServiceImpl implements PlaceService {

  private final DistrictRepository districtRepository;
  private final PlaceMapper placeMapper;
  private final PlaceRepository placeRepository;

  @Override
  @Transactional
  public PlaceResponse createPlace(final @NonNull PlaceCreateRequest request) {
    final District district = requireDistrict(request.districtId());
    final Place place = placeMapper.toEntity(request);
    place.setDistrict(district);
    final Place saved = placeRepository.save(place);
    log.info(
        "Created Place id={} districtId={}",
        saved.getId(),
        request.districtId());
    return placeMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deletePlace(final Integer id) {
    final Place place = requirePlace(id);
    if (placeRepository.existsByActiveTourReference(id)) {
      log.warn(
          "Place deletion rejected because active tours reference it id={}",
          id);
      throw new ConflictException(LocationMessageCode.PLACE_IN_USE);
    }
    place.setDeleted(true);
    placeRepository.save(place);
    log.info("Soft deleted Place id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public PlaceResponse getPlace(final Integer id) {
    return placeMapper.toResponse(requirePlace(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<PlaceResponse> getPlaces(
      final Integer districtId, final String name, final Pageable pageable) {
    if (null != districtId) {
      requireDistrict(districtId);
    }
    log.debug(
        "Searching places page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return placeRepository
        .search(districtId, normalizeFilter(name), pageable)
        .map(placeMapper::toResponse);
  }

  @Override
  @Transactional
  public PlaceResponse updatePlace(
      final Integer id, final @NonNull PlaceUpdateRequest request) {
    final PlaceEntity place = (PlaceEntity) requirePlace(id);
    final District district = requireDistrict(request.districtId());
    placeMapper.updateEntity(request, place);
    place.setDistrict(district);
    final Place saved = placeRepository.save(place);
    log.info("Updated Place id={}", saved.getId());
    return placeMapper.toResponse(saved);
  }

  private @NonNull District requireDistrict(final Integer id) {
    return districtRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                LocationMessageCode.DISTRICT_NOT_FOUND));
  }

  private @NonNull Place requirePlace(final Integer id) {
    return placeRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(LocationMessageCode.PLACE_NOT_FOUND));
  }

  private static @Nullable String normalizeFilter(final String value) {
    return null == value || value.isBlank() ? null : value.strip();
  }
}
