package com.nthn.tourflowbackend.modules.tour.controller;

import com.nthn.tourflowbackend.modules.tour.dto.CategoryCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryResponse;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for tour-category management. */
public interface CategoryController {

  /**
   * Creates a category after request validation.
   *
   * @param request validated category fields
   * @return the created category with HTTP 201
   */
  ResponseEntity<CategoryResponse> createCategory(
      @Valid CategoryCreateRequest request);

  /**
   * Soft deletes a category with no active tour groups.
   *
   * @param id category identifier
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteCategory(Integer id);

  /**
   * Lists active categories matching optional catalog filters.
   *
   * @param name optional category-name fragment
   * @param slug optional slug fragment
   * @param pageable requested page and sort order
   * @return a page of category responses with HTTP 200
   */
  Page<CategoryResponse> getCategories(
      String name, String slug, Pageable pageable);

  /**
   * Loads an active category by its identifier.
   *
   * @param id category identifier
   * @return the category response with HTTP 200
   */
  CategoryResponse getCategory(Integer id);

  /**
   * Replaces an active category's editable fields.
   *
   * @param id category identifier
   * @param request validated replacement fields
   * @return the updated category with HTTP 200
   */
  ResponseEntity<CategoryResponse> updateCategory(
      Integer id, @Valid CategoryUpdateRequest request);
}
