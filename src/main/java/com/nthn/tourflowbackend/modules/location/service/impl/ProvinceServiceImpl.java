package com.nthn.tourflowbackend.modules.location.service.impl;

import com.nthn.tourflowbackend.common.constant.message.LocationMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceResponse;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceUpdateRequest;
import com.nthn.tourflowbackend.modules.location.entity.ProvinceEntity;
import com.nthn.tourflowbackend.modules.location.mapper.ProvinceMapper;
import com.nthn.tourflowbackend.modules.location.model.Province;
import com.nthn.tourflowbackend.modules.location.repository.DistrictRepository;
import com.nthn.tourflowbackend.modules.location.repository.ProvinceRepository;
import com.nthn.tourflowbackend.modules.location.service.ProvinceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implements province operations through the domain repositories and mapper.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProvinceServiceImpl implements ProvinceService {

  private final DistrictRepository districtRepository;
  private final ProvinceMapper provinceMapper;
  private final ProvinceRepository provinceRepository;

  @Override
  @Transactional
  public ProvinceResponse createProvince(
      final @NonNull ProvinceCreateRequest request) {
    if (provinceRepository.existsByNameIgnoreCase(request.name())) {
      log.warn("Province creation rejected due to duplicate name");
      throw new ConflictException(LocationMessageCode.DUPLICATE_PROVINCE_NAME);
    }
    final Province saved =
        provinceRepository.save(provinceMapper.toEntity(request));
    log.info("Created Province id={}", saved.getId());
    return provinceMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteProvince(final Integer id) {
    final ProvinceEntity province = (ProvinceEntity) requireProvince(id);
    if (districtRepository.existsByProvinceId(id)) {
      log.warn(
          "Province deletion rejected because active districts exist id={}",
          id);
      throw new ConflictException(LocationMessageCode.PROVINCE_IN_USE);
    }
    province.setDeleted(true);
    provinceRepository.save(province);
    log.info("Soft deleted Province id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public ProvinceResponse getProvince(final Integer id) {
    return provinceMapper.toResponse(requireProvince(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<ProvinceResponse> getProvinces(
      final String name, final @NonNull Pageable pageable) {
    log.debug(
        "Searching provinces page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return provinceRepository
        .search(normalizeFilter(name), pageable)
        .map(provinceMapper::toResponse);
  }

  @Override
  @Transactional
  public ProvinceResponse updateProvince(
      final Integer id, final @NonNull ProvinceUpdateRequest request) {
    final ProvinceEntity province = (ProvinceEntity) requireProvince(id);
    if (provinceRepository.existsByNameIgnoreCaseAndIdNot(request.name(), id)) {
      log.warn("Province update rejected due to duplicate name id={}", id);
      throw new ConflictException(LocationMessageCode.DUPLICATE_PROVINCE_NAME);
    }
    provinceMapper.updateEntity(request, province);
    final Province saved = provinceRepository.save(province);
    log.info("Updated Province id={}", saved.getId());
    return provinceMapper.toResponse(saved);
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
