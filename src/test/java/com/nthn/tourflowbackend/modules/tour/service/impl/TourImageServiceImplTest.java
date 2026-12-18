package com.nthn.tourflowbackend.modules.tour.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageCreateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourImageEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourImageMapper;
import com.nthn.tourflowbackend.modules.tour.repository.TourImageRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TourImageServiceImplTest {

  private TourImageServiceImpl service;
  @Mock private TourImageMapper tourImageMapper;
  @Mock private TourImageRepository tourImageRepository;
  @Mock private TourRepository tourRepository;

  @Test
  void createImageRequiresAnActiveTour() {
    when(tourRepository.findById(9)).thenReturn(Optional.empty());
    final TourImageCreateRequest request =
        new TourImageCreateRequest(9, "https://example.test/image.jpg", 0);

    assertThrows(
        ResourceNotFoundException.class,
        () -> service.createTourImage(request));

    verify(tourImageRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @Test
  void deleteImageSoftDeletesAndSavesInsteadOfHardDeleting() {
    final TourImageEntity image = new TourImageEntity().setId(13);
    when(tourImageRepository.findById(13)).thenReturn(Optional.of(image));
    when(tourImageRepository.save(image)).thenReturn(image);

    service.deleteTourImage(13);

    assertTrue(image.isDeleted());
    verify(tourImageRepository).save(image);
    verify(tourImageRepository, never()).deleteById(13);
  }

  @BeforeEach
  void setUp() {
    service =
        new TourImageServiceImpl(
            tourImageMapper, tourImageRepository, tourRepository);
  }
}
