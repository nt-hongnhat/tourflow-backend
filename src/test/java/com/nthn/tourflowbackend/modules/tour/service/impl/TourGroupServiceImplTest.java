package com.nthn.tourflowbackend.modules.tour.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourGroupMapper;
import com.nthn.tourflowbackend.modules.tour.repository.CategoryRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TourGroupServiceImplTest {

  @Mock private CategoryRepository categoryRepository;
  @Mock private NewsRepository newsRepository;
  private TourGroupServiceImpl service;
  @Mock private TourGroupMapper tourGroupMapper;
  @Mock private TourGroupRepository tourGroupRepository;
  @Mock private TourRepository tourRepository;

  @Test
  void deleteTourGroupRejectsActiveTourReferences() {
    final TourGroupEntity group = new TourGroupEntity().setId(11);
    when(tourGroupRepository.findById(11)).thenReturn(Optional.of(group));
    when(tourRepository.findAllByTourGroupId(11))
        .thenReturn(List.of(new TourEntity()));

    assertThrows(ConflictException.class, () -> service.deleteTourGroup(11));

    verify(tourGroupRepository, never()).save(group);
  }

  @BeforeEach
  void setUp() {
    service =
        new TourGroupServiceImpl(
            categoryRepository,
            newsRepository,
            tourGroupMapper,
            tourGroupRepository,
            tourRepository);
  }
}
