package com.nthn.tourflowbackend.modules.tour.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.tour.entity.CategoryEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.CategoryMapper;
import com.nthn.tourflowbackend.modules.tour.repository.CategoryRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

  @Mock private CategoryMapper categoryMapper;
  @Mock private CategoryRepository categoryRepository;
  private CategoryServiceImpl service;
  @Mock private TourGroupRepository tourGroupRepository;

  @Test
  void deleteCategoryRejectsActiveGroups() {
    final CategoryEntity category = new CategoryEntity().setId(7);
    when(categoryRepository.findById(7)).thenReturn(Optional.of(category));
    when(tourGroupRepository.findAllByCategoryId(7))
        .thenReturn(List.of(new TourGroupEntity()));

    assertThrows(ConflictException.class, () -> service.deleteCategory(7));

    verify(categoryRepository, never()).save(category);
  }

  @Test
  void deleteCategorySoftDeletesAndSavesInsteadOfHardDeleting() {
    final CategoryEntity category = new CategoryEntity().setId(7);
    when(categoryRepository.findById(7)).thenReturn(Optional.of(category));
    when(tourGroupRepository.findAllByCategoryId(7)).thenReturn(List.of());
    when(categoryRepository.save(category)).thenReturn(category);

    service.deleteCategory(7);

    assertTrue(category.isDeleted());
    verify(categoryRepository).save(category);
    verify(categoryRepository, never()).deleteById(7);
  }

  @BeforeEach
  void setUp() {
    service =
        new CategoryServiceImpl(
            categoryMapper, categoryRepository, tourGroupRepository);
  }
}
