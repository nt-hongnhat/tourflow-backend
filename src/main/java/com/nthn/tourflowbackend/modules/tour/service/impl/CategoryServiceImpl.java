package com.nthn.tourflowbackend.modules.tour.service.impl;

import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryResponse;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.CategoryEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.CategoryMapper;
import com.nthn.tourflowbackend.modules.tour.model.Category;
import com.nthn.tourflowbackend.modules.tour.repository.CategoryRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import com.nthn.tourflowbackend.modules.tour.service.CategoryService;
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
 * Implements category operations through the domain repositories and mapper.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

  private final CategoryMapper categoryMapper;
  private final CategoryRepository categoryRepository;
  private final TourGroupRepository tourGroupRepository;

  @Override
  @Transactional
  public CategoryResponse createCategory(final CategoryCreateRequest request) {
    if (categoryRepository.existsBySlug(request.slug())) {
      throw new ConflictException(TourMessageCode.DUPLICATE_SLUG);
    }
    final Category saved =
        categoryRepository.save(categoryMapper.toEntity(request));
    log.info("Created Category id={}", saved.getId());
    return categoryMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteCategory(final Integer id) {
    final CategoryEntity category = (CategoryEntity) requireCategory(id);
    if (!tourGroupRepository.findAllByCategoryId(id).isEmpty()) {
      throw new ConflictException(TourMessageCode.CATEGORY_IN_USE);
    }
    category.setDeleted(true);
    categoryRepository.save(category);
    log.info("Soft deleted Category id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<CategoryResponse> getCategories(
      final String name, final String slug, final Pageable pageable) {
    log.debug(
        "Searching categories page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return categoryRepository
        .search(normalizeFilter(name), normalizeFilter(slug), pageable)
        .map(categoryMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public CategoryResponse getCategory(final Integer id) {
    return categoryMapper.toResponse(requireCategory(id));
  }

  @Override
  @Transactional
  public CategoryResponse updateCategory(
      final Integer id, final @NonNull CategoryUpdateRequest request) {
    final CategoryEntity category = (CategoryEntity) requireCategory(id);
    if (categoryRepository.existsBySlugAndIdNot(request.slug(), id)) {
      throw new ConflictException(TourMessageCode.DUPLICATE_SLUG);
    }
    categoryMapper.updateEntity(request, category);
    final Category saved = categoryRepository.save(category);
    log.info("Updated Category id={}", saved.getId());
    return categoryMapper.toResponse(saved);
  }

  /** Resolves an active category or raises its localized not-found error. */
  private @NonNull Category requireCategory(final Integer id) {
    return categoryRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(TourMessageCode.CATEGORY_NOT_FOUND));
  }

  /** Converts blank optional search values to {@code null}. */
  private static @Nullable String normalizeFilter(final String value) {
    return Objects.isNull(value) || value.isBlank() ? null : value.strip();
  }
}
