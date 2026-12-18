package com.nthn.tourflowbackend.modules.profile.service.impl;

import com.nthn.tourflowbackend.common.constant.message.ProfileMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyResponse;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import com.nthn.tourflowbackend.modules.profile.mapper.AgencyMapper;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import com.nthn.tourflowbackend.modules.profile.repository.AgencyRepository;
import com.nthn.tourflowbackend.modules.profile.service.AgencyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements agency operations using its domain repository and mapper. */
@Slf4j
@Service
@RequiredArgsConstructor
public class AgencyServiceImpl implements AgencyService {

  private final AgencyMapper agencyMapper;
  private final AgencyRepository agencyRepository;

  @Override
  @Transactional
  public AgencyResponse createAgency(
      final @NonNull AgencyCreateRequest request) {
    ensureAgencyPhoneAvailable(request.phone(), null);
    final Agency saved = agencyRepository.save(agencyMapper.toEntity(request));
    log.info("Created Agency id={}", saved.getId());
    return agencyMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteAgency(final Integer id) {
    final AgencyEntity agency = (AgencyEntity) requireAgency(id);
    agency.setDeleted(true);
    agencyRepository.save(agency);
    log.info("Soft deleted Agency id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<AgencyResponse> getAgencies(
      final String name,
      final String phone,
      final Boolean active,
      final @NonNull Pageable pageable) {
    log.debug(
        "Searching agencies page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return agencyRepository
        .search(normalizeFilter(name), normalizeFilter(phone), active, pageable)
        .map(agencyMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public AgencyResponse getAgency(final Integer id) {
    return agencyMapper.toResponse(requireAgency(id));
  }

  @Override
  @Transactional
  public AgencyResponse updateAgency(
      final Integer id, final @NonNull AgencyUpdateRequest request) {
    final AgencyEntity agency = (AgencyEntity) requireAgency(id);
    ensureAgencyPhoneAvailable(request.phone(), id);
    agencyMapper.updateEntity(request, agency);
    final Agency saved = agencyRepository.save(agency);
    log.info("Updated Agency id={}", saved.getId());
    return agencyMapper.toResponse(saved);
  }

  private void ensureAgencyPhoneAvailable(
      final String phone, final Integer currentId) {
    if (hasText(phone)
        && (null == currentId
            ? agencyRepository.existsByPhone(phone)
            : agencyRepository.existsByPhoneAndIdNot(phone, currentId))) {
      log.warn("Agency operation rejected due to duplicate phone number");
      throw new ConflictException(ProfileMessageCode.DUPLICATE_PHONE);
    }
  }

  private @NonNull Agency requireAgency(final Integer id) {
    return agencyRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(ProfileMessageCode.AGENCY_NOT_FOUND));
  }

  private static boolean hasText(final String value) {
    return null != value && !value.isBlank();
  }

  private static @Nullable String normalizeFilter(final String value) {
    return hasText(value) ? value.strip() : null;
  }
}
