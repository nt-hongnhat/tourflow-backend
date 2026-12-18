package com.nthn.tourflowbackend.modules.location.service.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.location.entity.ProvinceEntity;
import com.nthn.tourflowbackend.modules.location.mapper.ProvinceMapper;
import com.nthn.tourflowbackend.modules.location.repository.DistrictRepository;
import com.nthn.tourflowbackend.modules.location.repository.ProvinceRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProvinceServiceImplTest {

  @Mock private DistrictRepository districtRepository;
  @Mock private ProvinceMapper provinceMapper;
  @Mock private ProvinceRepository provinceRepository;

  private ProvinceServiceImpl service;

  @Test
  void deleteProvinceMarksEntityDeletedAndSavesInsteadOfHardDeleting() {
    final ProvinceEntity province = new ProvinceEntity().setId(5);
    when(provinceRepository.findById(5)).thenReturn(Optional.of(province));
    when(districtRepository.existsByProvinceId(5)).thenReturn(false);
    when(provinceRepository.save(province)).thenReturn(province);

    service.deleteProvince(5);

    assertTrue(province.isDeleted());
    assertNotNull(province.getLastModifiedDate().orElse(null));
    verify(provinceRepository).save(province);
    verify(provinceRepository, never()).deleteById(5);
  }

  @Test
  void deleteProvinceRejectsActiveDistrictDependencies() {
    final ProvinceEntity province = new ProvinceEntity().setId(4);
    when(provinceRepository.findById(4)).thenReturn(Optional.of(province));
    when(districtRepository.existsByProvinceId(4)).thenReturn(true);

    assertThrows(ConflictException.class, () -> service.deleteProvince(4));

    verify(provinceRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @BeforeEach
  void setUp() {
    service =
        new ProvinceServiceImpl(
            districtRepository, provinceMapper, provinceRepository);
  }
}
