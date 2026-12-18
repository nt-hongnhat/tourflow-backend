package com.nthn.tourflowbackend.modules.location.service.impl;

import com.nthn.tourflowbackend.common.constant.message.LocationMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.location.dto.DistrictCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.DistrictResponse;
import com.nthn.tourflowbackend.modules.location.dto.DistrictUpdateRequest;
import com.nthn.tourflowbackend.modules.location.entity.DistrictEntity;
import com.nthn.tourflowbackend.modules.location.mapper.DistrictMapper;
import com.nthn.tourflowbackend.modules.location.model.District;
import com.nthn.tourflowbackend.modules.location.model.Province;
import com.nthn.tourflowbackend.modules.location.repository.DistrictRepository;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import com.nthn.tourflowbackend.modules.location.repository.ProvinceRepository;
import com.nthn.tourflowbackend.modules.location.service.DistrictService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements district operations and validates their province association. */
@Slf4j
@Service
@RequiredArgsConstructor
public class DistrictServiceImpl implements DistrictService {

  private final DistrictMapper districtMapper;
  private final DistrictRepository districtRepository;
  private final PlaceRepository placeRepository;
  private final ProvinceRepository provinceRepository;

  @Override
  @Transactional
  public DistrictResponse createDistrict(
      final @NonNull DistrictCreateRequest request) {
    final Province province = requireProvince(request.provinceId());
    if (districtRepository.existsByProvinceIdAndNameIgnoreCase(
        request.provinceId(), request.name())) {
      log.warn("District creation rejected due to duplicate name");
      throw new ConflictException(LocationMessageCode.DUPLICATE_DISTRICT_NAME);
    }
    final District district = districtMapper.toEntity(request);
    district.setProvince(province);
    final District saved = districtRepository.save(district);
    log.info(
        "Created District id={} provinceId={}",
        saved.getId(),
        request.provinceId());
    return districtMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteDistrict(final Integer id) {
    final District district = requireDistrict(id);
    if (placeRepository.existsByDistrictId(id)) {
      log.warn(
          "District deletion rejected because active places exist id={}", id);
      throw new ConflictException(LocationMessageCode.DISTRICT_IN_USE);
    }
    district.setDeleted(true);
    districtRepository.save(district);
    log.info("Soft deleted District id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public DistrictResponse getDistrict(final Integer id) {
    return districtMapper.toResponse(requireDistrict(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<DistrictResponse> getDistricts(
      final Integer provinceId, final String name, final Pageable pageable) {
    if (null != provinceId) {
      requireProvince(provinceId);
    }
    log.debug(
        "Searching districts page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return districtRepository
        .search(provinceId, normalizeFilter(name), pageable)
        .map(districtMapper::toResponse);
  }

  @Override
  @Transactional
  public DistrictResponse updateDistrict(
      final Integer id, final @NonNull DistrictUpdateRequest request) {
    final DistrictEntity district = (DistrictEntity) requireDistrict(id);
    final Province province = requireProvince(request.provinceId());
    if (districtRepository.existsByProvinceIdAndNameIgnoreCaseAndIdNot(
        request.provinceId(), request.name(), id)) {
      log.warn("District update rejected due to duplicate name id={}", id);
      throw new ConflictException(LocationMessageCode.DUPLICATE_DISTRICT_NAME);
    }
    districtMapper.updateEntity(request, district);
    district.setProvince(province);
    final District saved = districtRepository.save(district);
    log.info("Updated District id={}", saved.getId());
    return districtMapper.toResponse(saved);
  }

  private @NonNull District requireDistrict(final Integer id) {
    return districtRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                LocationMessageCode.DISTRICT_NOT_FOUND));
  }

  private @NonNull Province requireProvince(final Integer id) {
    return provinceRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                LocationMessageCode.PROVINCE_NOT_FOUND));
  }

  private static @Nullable String normalizeFilter(final String value) {
    return null == value || value.isBlank() ? null : value.strip();
  }
}
