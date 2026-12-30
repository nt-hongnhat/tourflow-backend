package com.nthn.tourflowbackend.modules.inventory.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.SurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TicketSurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.mapper.TicketSurchargeMapper;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import com.nthn.tourflowbackend.modules.inventory.repository.SurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TicketSurchargeServiceImplTest {

  private TicketSurchargeServiceImpl service;
  @Mock private SurchargeRepository surchargeRepository;
  @Mock private TourTicketRepository ticketRepository;
  @Mock private TicketSurchargeMapper ticketSurchargeMapper;
  @Mock private TicketSurchargeRepository ticketSurchargeRepository;

  @Test
  void createAssignmentRejectsPreviouslyUsedCompositeKey() {
    final TicketSurchargeId id = new TicketSurchargeId(4, 7);
    when(ticketRepository.findById(4))
        .thenReturn(Optional.of(new TourTicketEntity().setId(4)));
    when(surchargeRepository.findById(7))
        .thenReturn(Optional.of(new SurchargeEntity().setId(7)));
    when(ticketSurchargeRepository.existsByIdIncludingDeleted(id))
        .thenReturn(true);

    assertThrows(
        ConflictException.class,
        () -> service.createAssignment(new TicketSurchargeCreateRequest(4, 7)));

    verify(ticketSurchargeRepository, never()).save(any());
  }

  @Test
  void deleteAssignmentSoftDeletesInsteadOfHardDeleting() {
    final TicketSurchargeId id = new TicketSurchargeId(4, 7);
    final TicketSurchargeEntity assignment =
        new TicketSurchargeEntity().setId(id);
    when(ticketSurchargeRepository.findById(id))
        .thenReturn(Optional.of(assignment));
    when(ticketSurchargeRepository.save(assignment)).thenReturn(assignment);

    service.deleteAssignment(id);

    assertTrue(assignment.isDeleted());
    verify(ticketSurchargeRepository).save(assignment);
    verify(ticketSurchargeRepository, never()).deleteById(id);
  }

  @BeforeEach
  void setUp() {
    service =
        new TicketSurchargeServiceImpl(
            surchargeRepository,
            ticketSurchargeMapper,
            ticketSurchargeRepository,
            ticketRepository);
  }
}
