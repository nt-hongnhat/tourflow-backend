package com.nthn.tourflowbackend.modules.inventory.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.SurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.mapper.SurchargeMapper;
import com.nthn.tourflowbackend.modules.inventory.repository.SurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SurchargeServiceImplTest {

  private SurchargeServiceImpl service;
  @Mock private SurchargeMapper surchargeMapper;
  @Mock private SurchargeRepository surchargeRepository;
  @Mock private TicketSurchargeRepository ticketSurchargeRepository;

  @Test
  void createSurchargeRejectsAnExistingName() {
    when(surchargeRepository.findByName("Bag fee"))
        .thenReturn(Optional.of(new SurchargeEntity().setId(12)));

    assertThrows(
        ConflictException.class,
        () ->
            service.createSurcharge(
                new SurchargeCreateRequest("Bag fee", new BigDecimal("5.00"))));

    verify(surchargeRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @Test
  void deleteSurchargeSoftDeletesInsteadOfHardDeleting() {
    final SurchargeEntity surcharge = new SurchargeEntity().setId(12);
    when(surchargeRepository.findById(12)).thenReturn(Optional.of(surcharge));
    when(ticketSurchargeRepository.findAllBySurchargeId(12))
        .thenReturn(List.of());
    when(surchargeRepository.save(surcharge)).thenReturn(surcharge);

    service.deleteSurcharge(12);

    assertTrue(surcharge.isDeleted());
    verify(surchargeRepository).save(surcharge);
    verify(surchargeRepository, never()).deleteById(12);
  }

  @BeforeEach
  void setUp() {
    service =
        new SurchargeServiceImpl(
            surchargeMapper, surchargeRepository, ticketSurchargeRepository);
  }
}
