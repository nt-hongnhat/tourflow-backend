package com.nthn.tourflowbackend.modules.tour.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourDestinationMapper;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import com.nthn.tourflowbackend.modules.tour.repository.TourDestinationRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TourDestinationServiceImplTest {

  @Mock private PlaceRepository placeRepository;
  private TourDestinationServiceImpl service;
  @Mock private TourDestinationMapper tourDestinationMapper;
  @Mock private TourDestinationRepository tourDestinationRepository;
  @Mock private TourRepository tourRepository;

  @Test
  void createDestinationRejectsExistingCompositeKey() {
    final TourDestinationCreateRequest request =
        new TourDestinationCreateRequest(2, 8, 1);
    when(tourRepository.findById(2))
        .thenReturn(Optional.of(new TourEntity().setId(2)));
    when(placeRepository.findById(8))
        .thenReturn(Optional.of(new PlaceEntity().setId(8)));
    when(tourDestinationRepository.existsByIdIncludingDeleted(
            new TourDestinationId(2, 8)))
        .thenReturn(true);

    assertThrows(
        ConflictException.class, () -> service.createTourDestination(request));

    verify(tourDestinationRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @Test
  void deleteDestinationSoftDeletesAndSavesInsteadOfHardDeleting() {
    final TourDestinationId id = new TourDestinationId(2, 8);
    final TourDestinationEntity destination =
        new TourDestinationEntity().setId(id);
    when(tourDestinationRepository.findById(id))
        .thenReturn(Optional.of(destination));
    when(tourDestinationRepository.save(destination)).thenReturn(destination);

    service.deleteTourDestination(id);

    assertTrue(destination.isDeleted());
    verify(tourDestinationRepository).save(destination);
    verify(tourDestinationRepository, never()).deleteById(id);
  }

  @BeforeEach
  void setUp() {
    service =
        new TourDestinationServiceImpl(
            placeRepository,
            tourDestinationMapper,
            tourDestinationRepository,
            tourRepository);
  }

  @Test
  void updateDestinationRejectsCompositeKeyChanges() {
    final TourDestinationId id = new TourDestinationId(2, 8);
    final TourDestinationEntity destination =
        new TourDestinationEntity().setId(id);
    when(tourDestinationRepository.findById(id))
        .thenReturn(Optional.of(destination));
    final TourDestinationUpdateRequest request =
        new TourDestinationUpdateRequest(3, 8, 2);

    assertThrows(
        InvalidStateException.class,
        () -> service.updateTourDestination(id, request));

    verify(tourDestinationRepository, never()).save(destination);
  }
}
