package com.nthn.tourflowbackend.modules.tour.service;

import com.nthn.tourflowbackend.modules.tour.dto.CategoryCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryResponse;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for tour categories. */
public interface CategoryService {

  /**
   * Creates a category after checking its active unique slug.
   *
   * @param request validated category fields
   * @return the persisted category response
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     slug is already in use
   */
  CategoryResponse createCategory(CategoryCreateRequest request);

  /**
   * Soft deletes a category that has no active tour groups.
   *
   * @param id category identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the category does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active tour groups still reference it
   */
  void deleteCategory(Integer id);

  /**
   * Searches active categories by optional name and slug fragments.
   *
   * @param name optional case-insensitive category-name fragment
   * @param slug optional case-insensitive slug fragment
   * @param pageable requested page and sort order
   * @return the requested page of category responses
   */
  Page<CategoryResponse> getCategories(
      String name, String slug, Pageable pageable);

  /**
   * Loads an active category.
   *
   * @param id category identifier
   * @return the category response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the category is missing or soft deleted
   */
  CategoryResponse getCategory(Integer id);

  /**
   * Updates an active category while preserving slug uniqueness.
   *
   * @param id category identifier
   * @param request validated replacement fields
   * @return the updated category response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the category does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     new slug belongs to another category
   */
  CategoryResponse updateCategory(Integer id, CategoryUpdateRequest request);
}
