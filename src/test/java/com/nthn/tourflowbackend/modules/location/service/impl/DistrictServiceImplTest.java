package com.nthn.tourflowbackend.modules.location.service.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.location.dto.DistrictCreateRequest;
import com.nthn.tourflowbackend.modules.location.entity.DistrictEntity;
import com.nthn.tourflowbackend.modules.location.mapper.DistrictMapper;
import com.nthn.tourflowbackend.modules.location.repository.DistrictRepository;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import com.nthn.tourflowbackend.modules.location.repository.ProvinceRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DistrictServiceImplTest {

  @Mock private DistrictMapper districtMapper;
  @Mock private DistrictRepository districtRepository;
  @Mock private PlaceRepository placeRepository;
  @Mock private ProvinceRepository provinceRepository;

  private DistrictServiceImpl service;

  @Test
  void createDistrictRejectsMissingProvince() {
    when(provinceRepository.findById(12)).thenReturn(Optional.empty());

    assertThrows(
        ResourceNotFoundException.class,
        () ->
            service.createDistrict(new DistrictCreateRequest(12, "District")));

    verify(districtRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @Test
  void deleteDistrictMarksEntityDeletedAndSavesInsteadOfHardDeleting() {
    final DistrictEntity district = new DistrictEntity().setId(5);
    when(districtRepository.findById(5)).thenReturn(Optional.of(district));
    when(placeRepository.existsByDistrictId(5)).thenReturn(false);
    when(districtRepository.save(district)).thenReturn(district);

    service.deleteDistrict(5);

    assertTrue(district.isDeleted());
    assertNotNull(district.getLastModifiedDate().orElse(null));
    verify(districtRepository).save(district);
    verify(districtRepository, never()).deleteById(5);
  }

  @BeforeEach
  void setUp() {
    service =
        new DistrictServiceImpl(
            districtMapper,
            districtRepository,
            placeRepository,
            provinceRepository);
  }
}
