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
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.mapper.TourDepartureMapper;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TourDepartureServiceImplTest {

  @Mock private TourDepartureMapper departureMapper;
  @Mock private TourDepartureRepository departureRepository;
  @Mock private BookingDetailRepository bookingDetailRepository;
  private TourDepartureServiceImpl service;
  @Mock private TourTicketRepository ticketRepository;
  @Mock private TourRepository tourRepository;

  @Test
  void createDepartureResolvesAndAttachesActiveTour() {
    final TourDepartureCreateRequest request =
        new TourDepartureCreateRequest(
            3,
            LocalDate.parse("2026-08-01"),
            LocalDate.parse("2026-08-03"),
            20,
            20,
            "OPEN");
    final TourEntity tour = new TourEntity().setId(3).setActive(true);
    final TourDepartureEntity departure = new TourDepartureEntity();
    final TourDepartureResponse response =
        new TourDepartureResponse(8, 3, null, null, 20, 20, "OPEN", null, null);
    when(tourRepository.findById(3)).thenReturn(Optional.of(tour));
    when(departureMapper.toEntity(request)).thenReturn(departure);
    when(departureRepository.save(departure)).thenReturn(departure);
    when(departureMapper.toResponse(departure)).thenReturn(response);

    assertEquals(response, service.createDeparture(request));
    assertEquals(3, departure.getTour().getId());
    verify(departureRepository).save(departure);
  }

  @Test
  void deleteDepartureRejectsActiveTickets() {
    final TourDepartureEntity departure = new TourDepartureEntity().setId(8);
    when(departureRepository.findById(8)).thenReturn(Optional.of(departure));
    when(ticketRepository.findAllByDepartureId(8))
        .thenReturn(List.of(new TourTicketEntity()));

    assertThrows(ConflictException.class, () -> service.deleteDeparture(8));

    verify(departureRepository, never()).save(departure);
  }

  @BeforeEach
  void setUp() {
    service =
        new TourDepartureServiceImpl(
            departureMapper,
            departureRepository,
            bookingDetailRepository,
            ticketRepository,
            tourRepository);
  }

  @Test
  void updateDepartureRejectsCapacityBelowReservedBookingSlots() {
    final TourEntity tour = new TourEntity().setId(3).setActive(true);
    final TourDepartureEntity departure = new TourDepartureEntity();
    departure.setId(8);
    departure.setTour(tour);
    departure.setAvailableSlot(8);
    departure.setMaxSlot(10);
    final TourTicketEntity ticket = new TourTicketEntity().setId(9);
    final BookingEntity booking = new BookingEntity();
    booking.setPaymentStatus("PENDING");
    final BookingDetailEntity detail = new BookingDetailEntity();
    detail.setBooking(booking);
    detail.setQuantity(2);
    when(departureRepository.findByIdForUpdate(8))
        .thenReturn(Optional.of(departure));
    when(tourRepository.findById(3)).thenReturn(Optional.of(tour));
    when(ticketRepository.findAllByDepartureId(8)).thenReturn(List.of(ticket));
    when(bookingDetailRepository.findAllByTourTicketId(9))
        .thenReturn(List.of(detail));

    assertThrows(
        ConflictException.class,
        () ->
            service.updateDeparture(
                8,
                new TourDepartureUpdateRequest(
                    3,
                    LocalDate.parse("2026-08-01"),
                    LocalDate.parse("2026-08-03"),
                    10,
                    9,
                    "OPEN")));

    verify(departureRepository, never()).save(departure);
  }
}
