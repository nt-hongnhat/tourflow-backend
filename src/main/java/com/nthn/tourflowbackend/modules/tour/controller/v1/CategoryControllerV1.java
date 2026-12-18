package com.nthn.tourflowbackend.modules.tour.controller.v1;

import com.nthn.tourflowbackend.modules.tour.controller.CategoryController;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryResponse;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Version 1 REST endpoints for categories, secured by tour permissions. */
@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
@Slf4j
public class CategoryControllerV1 implements CategoryController {

  private final CategoryService categoryService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('tour:create')")
  public ResponseEntity<CategoryResponse> createCategory(
      @Valid @RequestBody final CategoryCreateRequest request) {
    log.debug("Creating tour category");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(categoryService.createCategory(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:delete')")
  public ResponseEntity<Void> deleteCategory(@PathVariable final Integer id) {
    log.debug("Soft-deleting tour category id={}", id);
    categoryService.deleteCategory(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  public CategoryResponse getCategory(@PathVariable final Integer id) {
    log.debug("Loading tour category id={}", id);
    return categoryService.getCategory(id);
  }

  @Override
  @GetMapping
  public Page<CategoryResponse> getCategories(
      @RequestParam(required = false) final String name,
      @RequestParam(required = false) final String slug,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing tour categories");
    return categoryService.getCategories(name, slug, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:update')")
  public ResponseEntity<CategoryResponse> updateCategory(
      @PathVariable final Integer id,
      @Valid @RequestBody final CategoryUpdateRequest request) {
    log.debug("Updating tour category id={}", id);
    return ResponseEntity.ok(categoryService.updateCategory(id, request));
  }
}
