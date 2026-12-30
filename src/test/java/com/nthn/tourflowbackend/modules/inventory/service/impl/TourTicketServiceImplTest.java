package com.nthn.tourflowbackend.modules.inventory.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.booking.entity.BookingDetailEntity;
import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import com.nthn.tourflowbackend.modules.booking.repository.BookingDetailRepository;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketResponse;
import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.mapper.TourTicketMapper;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import com.nthn.tourflowbackend.modules.profile.repository.AgencyRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TourTicketServiceImplTest {

  @Mock private AgencyRepository agencyRepository;
  @Mock private BookingDetailRepository bookingDetailRepository;
  @Mock private TourDepartureRepository departureRepository;
  private TourTicketServiceImpl service;
  @Mock private TourTicketMapper ticketMapper;
  @Mock private TourTicketRepository ticketRepository;
  @Mock private TicketSurchargeRepository ticketSurchargeRepository;

  @Test
  void createTicketResolvesActiveDepartureAndAgency() {
    final TourTicketCreateRequest request =
        new TourTicketCreateRequest(
            5, 6, "Adult", "ADULT", new BigDecimal("125.00"), 14);
    final TourDepartureEntity departure = new TourDepartureEntity().setId(5);
    final AgencyEntity agency =
        new AgencyEntity().setId(6).setActive(Boolean.TRUE);
    final TourTicketEntity ticket = new TourTicketEntity();
    final TourTicketResponse response =
        new TourTicketResponse(
            9,
            5,
            6,
            "Adult",
            "ADULT",
            new BigDecimal("125.00"),
            14,
            null,
            null);
    when(departureRepository.findById(5)).thenReturn(Optional.of(departure));
    when(agencyRepository.findById(6)).thenReturn(Optional.of(agency));
    when(ticketMapper.toEntity(request)).thenReturn(ticket);
    when(ticketRepository.save(ticket)).thenReturn(ticket);
    when(ticketMapper.toResponse(ticket)).thenReturn(response);

    assertEquals(response, service.createTicket(request));
    assertEquals(5, ticket.getDeparture().getId());
    assertEquals(6, ticket.getAgency().getId());
    verify(ticketRepository).save(ticket);
  }

  @Test
  void deleteTicketRejectsActiveBookingDetails() {
    final TourTicketEntity ticket = new TourTicketEntity().setId(9);
    final BookingDetailEntity detail = new BookingDetailEntity();
    final BookingEntity booking = new BookingEntity();
    booking.setPaymentStatus("PENDING");
    detail.setBooking(booking);
    when(ticketRepository.findByIdForUpdate(9)).thenReturn(Optional.of(ticket));
    when(bookingDetailRepository.findAllByTourTicketId(9))
        .thenReturn(List.of(detail));

    assertThrows(ConflictException.class, () -> service.deleteTicket(9));

    verify(ticketRepository, never()).save(ticket);
  }

  @BeforeEach
  void setUp() {
    service =
        new TourTicketServiceImpl(
            agencyRepository,
            bookingDetailRepository,
            departureRepository,
            ticketMapper,
            ticketRepository,
            ticketSurchargeRepository);
  }
}
