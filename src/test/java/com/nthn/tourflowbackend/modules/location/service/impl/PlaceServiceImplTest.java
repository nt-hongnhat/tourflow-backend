package com.nthn.tourflowbackend.modules.location.service.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.mapper.PlaceMapper;
import com.nthn.tourflowbackend.modules.location.repository.DistrictRepository;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PlaceServiceImplTest {

  @Mock private DistrictRepository districtRepository;
  @Mock private PlaceMapper placeMapper;
  @Mock private PlaceRepository placeRepository;

  private PlaceServiceImpl service;

  @Test
  void deletePlaceMarksEntityDeletedAndSavesInsteadOfHardDeleting() {
    final PlaceEntity place = new PlaceEntity().setId(6);
    when(placeRepository.findById(6)).thenReturn(Optional.of(place));
    when(placeRepository.existsByActiveTourReference(6)).thenReturn(false);
    when(placeRepository.save(place)).thenReturn(place);

    service.deletePlace(6);

    assertTrue(place.isDeleted());
    assertNotNull(place.getLastModifiedDate().orElse(null));
    verify(placeRepository).save(place);
    verify(placeRepository, never()).deleteById(6);
  }

  @Test
  void deletePlaceRejectsActiveTourReferences() {
    final PlaceEntity place = new PlaceEntity().setId(6);
    when(placeRepository.findById(6)).thenReturn(Optional.of(place));
    when(placeRepository.existsByActiveTourReference(6)).thenReturn(true);

    assertThrows(ConflictException.class, () -> service.deletePlace(6));

    verify(placeRepository, never()).save(org.mockito.ArgumentMatchers.any());
  }

  @BeforeEach
  void setUp() {
    service =
        new PlaceServiceImpl(districtRepository, placeMapper, placeRepository);
  }
}
