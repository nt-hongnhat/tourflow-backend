package com.nthn.tourflowbackend.modules.inventory.service.impl;

import com.nthn.tourflowbackend.common.constant.message.InventoryMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.SurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.mapper.SurchargeMapper;
import com.nthn.tourflowbackend.modules.inventory.model.Surcharge;
import com.nthn.tourflowbackend.modules.inventory.repository.SurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.service.SurchargeService;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implements surcharge lifecycle operations and protects active assignments.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SurchargeServiceImpl implements SurchargeService {

  private final SurchargeMapper surchargeMapper;
  private final SurchargeRepository surchargeRepository;
  private final TicketSurchargeRepository ticketSurchargeRepository;

  @Override
  @Transactional
  public SurchargeResponse createSurcharge(
      final SurchargeCreateRequest request) {
    final String name = normalizeName(request.name());
    ensureNameAvailable(name, null);
    final SurchargeEntity surcharge =
        surchargeMapper.toEntity(
            new SurchargeCreateRequest(name, request.value()));
    final Surcharge saved = surchargeRepository.save(surcharge);
    log.info("Created Surcharge id={}", saved.getId());
    return surchargeMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteSurcharge(final Integer id) {
    final Surcharge surcharge = requireSurcharge(id);
    if (!ticketSurchargeRepository.findAllBySurchargeId(id).isEmpty()) {
      throw new ConflictException(InventoryMessageCode.SURCHARGE_IN_USE);
    }
    surcharge.setDeleted(true);
    surchargeRepository.save(surcharge);
    log.info("Soft deleted Surcharge id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<SurchargeResponse> getSurcharges(
      final String name, final Pageable pageable) {
    log.debug(
        "Searching surcharges page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return surchargeRepository
        .search(normalizeFilter(name), pageable)
        .map(surchargeMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public SurchargeResponse getSurcharge(final Integer id) {
    return surchargeMapper.toResponse(requireSurcharge(id));
  }

  @Override
  @Transactional
  public SurchargeResponse updateSurcharge(
      final Integer id, final SurchargeUpdateRequest request) {
    final Surcharge surcharge = requireSurcharge(id);
    final String name = normalizeName(request.name());
    ensureNameAvailable(name, id);
    final SurchargeEntity entity = (SurchargeEntity) surcharge;
    surchargeMapper.updateEntity(
        new SurchargeUpdateRequest(name, request.value()), entity);
    final Surcharge saved = surchargeRepository.save(entity);
    log.info("Updated Surcharge id={}", saved.getId());
    return surchargeMapper.toResponse(saved);
  }

  /** Ensures an active surcharge does not already own the requested name. */
  private void ensureNameAvailable(final String name, final Integer currentId) {
    surchargeRepository
        .findByName(name)
        .filter(existing -> !Objects.equals(existing.getId(), currentId))
        .ifPresent(existing -> {
          throw new ConflictException(
              InventoryMessageCode.DUPLICATE_SURCHARGE_NAME);
        });
  }

  /** Resolves an active surcharge or raises its localized not-found error. */
  private @NonNull Surcharge requireSurcharge(final Integer id) {
    return surchargeRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.SURCHARGE_NOT_FOUND));
  }

  /** Trims optional search input and treats blank filters as absent. */
  private static @Nullable String normalizeFilter(final String value) {
    return Objects.isNull(value) || value.isBlank() ? null : value.strip();
  }

  /** Trims a required natural name before persistence and uniqueness checks. */
  private static String normalizeName(final @NonNull String name) {
    return name.strip();
  }
}
