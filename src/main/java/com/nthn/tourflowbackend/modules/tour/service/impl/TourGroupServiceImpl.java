package com.nthn.tourflowbackend.modules.tour.service.impl;

import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourGroupMapper;
import com.nthn.tourflowbackend.modules.tour.model.Category;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import com.nthn.tourflowbackend.modules.tour.repository.CategoryRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import com.nthn.tourflowbackend.modules.tour.service.TourGroupService;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements tour-group operations with active-category validation. */
@Slf4j
@Service
@RequiredArgsConstructor
public class TourGroupServiceImpl implements TourGroupService {

  private final CategoryRepository categoryRepository;
  private final NewsRepository newsRepository;
  private final TourGroupMapper tourGroupMapper;
  private final TourGroupRepository tourGroupRepository;
  private final TourRepository tourRepository;

  @Override
  @Transactional
  public TourGroupResponse createTourGroup(
      final TourGroupCreateRequest request) {
    if (tourGroupRepository.existsBySlug(request.slug())) {
      throw new ConflictException(TourMessageCode.DUPLICATE_SLUG);
    }
    final Category category = requireCategory(request.categoryId());
    final TourGroupEntity group = tourGroupMapper.toEntity(request);
    group.setCategory(category);
    final TourGroup saved = tourGroupRepository.save(group);
    log.info("Created TourGroup id={}", saved.getId());
    return tourGroupMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteTourGroup(final Integer id) {
    final TourGroupEntity group = (TourGroupEntity) requireTourGroup(id);
    if (!tourRepository.findAllByTourGroupId(id).isEmpty()
        || !newsRepository
            .findAllByTourGroupIdOrderByCreatedDateDesc(id)
            .isEmpty()) {
      throw new ConflictException(TourMessageCode.TOUR_GROUP_IN_USE);
    }
    group.setDeleted(true);
    tourGroupRepository.save(group);
    log.info("Soft deleted TourGroup id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public TourGroupResponse getTourGroup(final Integer id) {
    return tourGroupMapper.toResponse(requireTourGroup(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<TourGroupResponse> getTourGroups(
      final Integer categoryId,
      final String name,
      final String slug,
      final Pageable pageable) {
    if (Objects.nonNull(categoryId)) {
      requireCategory(categoryId);
    }
    log.debug(
        "Searching tour groups categoryId={} page={} size={}",
        categoryId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return tourGroupRepository
        .search(
            categoryId, normalizeFilter(name), normalizeFilter(slug), pageable)
        .map(tourGroupMapper::toResponse);
  }

  @Override
  @Transactional
  public TourGroupResponse updateTourGroup(
      final Integer id, final TourGroupUpdateRequest request) {
    final TourGroupEntity group = (TourGroupEntity) requireTourGroup(id);
    if (tourGroupRepository.existsBySlugAndIdNot(request.slug(), id)) {
      throw new ConflictException(TourMessageCode.DUPLICATE_SLUG);
    }
    group.setCategory(requireCategory(request.categoryId()));
    tourGroupMapper.updateEntity(request, group);
    final TourGroup saved = tourGroupRepository.save(group);
    log.info("Updated TourGroup id={}", saved.getId());
    return tourGroupMapper.toResponse(saved);
  }

  /** Resolves an active category or raises its localized not-found error. */
  private Category requireCategory(final Integer id) {
    return categoryRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(TourMessageCode.CATEGORY_NOT_FOUND));
  }

  /** Resolves an active group or raises its localized not-found error. */
  private TourGroup requireTourGroup(final Integer id) {
    return tourGroupRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                TourMessageCode.TOUR_GROUP_NOT_FOUND));
  }

  /** Converts blank optional search values to {@code null}. */
  private static String normalizeFilter(final String value) {
    return Objects.isNull(value) || value.isBlank() ? null : value.strip();
  }
}
