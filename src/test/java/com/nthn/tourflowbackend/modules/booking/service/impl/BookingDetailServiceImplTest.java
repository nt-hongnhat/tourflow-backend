package com.nthn.tourflowbackend.modules.booking.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.InsufficientInventoryException;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailResponse;
import com.nthn.tourflowbackend.modules.booking.entity.BookingDetailEntity;
import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import com.nthn.tourflowbackend.modules.booking.mapper.BookingDetailMapper;
import com.nthn.tourflowbackend.modules.booking.repository.BookingDetailRepository;
import com.nthn.tourflowbackend.modules.booking.repository.BookingRepository;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookingDetailServiceImplTest {

  @Mock private BookingRepository bookingRepository;
  @Mock private TourDepartureRepository departureRepository;
  @Mock private BookingDetailMapper detailMapper;
  @Mock private BookingDetailRepository detailRepository;
  private BookingDetailServiceImpl service;
  @Mock private TourTicketRepository ticketRepository;
  @Mock private TicketSurchargeRepository ticketSurchargeRepository;

  @Test
  void createDetailRejectsAnotherAccountsBooking() {
    final BookingEntity booking = booking(19);
    when(bookingRepository.findByIdForUpdate(19))
        .thenReturn(Optional.of(booking));

    assertThrows(
        ForbiddenOperationException.class,
        () ->
            service.createDetail(19, new BookingDetailCreateRequest(12, 1), 8));

    verify(ticketRepository, never()).findByIdForUpdate(12);
  }

  @Test
  void createDetailRejectsInsufficientDepartureCapacity() {
    final BookingEntity booking = booking(19);
    final TourDepartureEntity departure = departure(1);
    final TourTicketEntity ticket = ticket(12, departure);
    when(bookingRepository.findByIdForUpdate(19))
        .thenReturn(Optional.of(booking));
    when(ticketRepository.findByIdForUpdate(12))
        .thenReturn(Optional.of(ticket));
    when(detailRepository.findAllByTourTicketId(12)).thenReturn(List.of());
    when(departureRepository.findByIdForUpdate(5))
        .thenReturn(Optional.of(departure));

    assertThrows(
        InsufficientInventoryException.class,
        () ->
            service.createDetail(19, new BookingDetailCreateRequest(12, 2), 7));

    verify(detailRepository, never()).saveAll(anyList());
  }

  @Test
  void createDetailRejectsTicketQuotaAlreadyReservedByAnotherBooking() {
    final BookingEntity booking = booking(19);
    final TourDepartureEntity departure = departure(5);
    final TourTicketEntity ticket = ticket(12, departure);
    final BookingDetailEntity alreadyReserved = new BookingDetailEntity();
    alreadyReserved.setId(29);
    alreadyReserved.setQuantity(5);
    alreadyReserved.setBooking(booking(18));
    when(bookingRepository.findByIdForUpdate(19))
        .thenReturn(Optional.of(booking));
    when(ticketRepository.findByIdForUpdate(12))
        .thenReturn(Optional.of(ticket));
    when(detailRepository.findAllByTourTicketId(12))
        .thenReturn(List.of(alreadyReserved));

    assertThrows(
        InsufficientInventoryException.class,
        () ->
            service.createDetail(19, new BookingDetailCreateRequest(12, 1), 7));

    verify(departureRepository, never()).findByIdForUpdate(5);
    verify(detailRepository, never()).saveAll(anyList());
  }

  @Test
  void createDetailReservesDepartureCapacityAndSnapshotsTicketPrice() {
    final BookingEntity booking = booking(19);
    final TourDepartureEntity departure = departure(5);
    final TourTicketEntity ticket = ticket(12, departure);
    final BookingDetailCreateRequest request =
        new BookingDetailCreateRequest(12, 2);
    final BookingDetailEntity detail = new BookingDetailEntity();
    final BookingDetailResponse response =
        new BookingDetailResponse(
            31,
            19,
            12,
            2,
            new BigDecimal("45.00"),
            BigDecimal.ZERO,
            null,
            null);
    when(bookingRepository.findByIdForUpdate(19))
        .thenReturn(Optional.of(booking));
    when(ticketRepository.findByIdForUpdate(12))
        .thenReturn(Optional.of(ticket));
    when(detailRepository.findAllByTourTicketId(12)).thenReturn(List.of());
    when(departureRepository.findByIdForUpdate(5))
        .thenReturn(Optional.of(departure));
    when(ticketSurchargeRepository.findAllByTourTicketId(12))
        .thenReturn(List.of());
    when(detailMapper.toEntity(request)).thenReturn(detail);
    when(detailRepository.saveAll(anyList()))
        .thenAnswer(invocation -> invocation.getArgument(0));
    when(detailMapper.toResponse(detail)).thenReturn(response);

    assertEquals(response, service.createDetail(19, request, 7));

    assertEquals(3, departure.getAvailableSlot());
    assertEquals(new BigDecimal("45.00"), detail.getUnitPrice());
    assertEquals(BigDecimal.ZERO, detail.getSurchargeAmount());
    verify(departureRepository).save(departure);
  }

  @BeforeEach
  void setUp() {
    service =
        new BookingDetailServiceImpl(
            bookingRepository,
            departureRepository,
            detailMapper,
            detailRepository,
            ticketRepository,
            ticketSurchargeRepository);
  }

  private static BookingEntity booking(final Integer id) {
    final CustomerEntity customer = new CustomerEntity();
    customer.setId(7);
    customer.setAccount(new AccountEntity().setId(7));
    final BookingEntity booking = new BookingEntity();
    booking.setId(id);
    booking.setPaymentStatus("PENDING");
    booking.setCustomer(customer);
    return booking;
  }

  private static TourDepartureEntity departure(final Integer availableSlots) {
    final TourDepartureEntity departure = new TourDepartureEntity();
    departure.setId(5);
    departure.setStatus("OPEN");
    departure.setAvailableSlot(availableSlots);
    departure.setMaxSlot(10);
    return departure;
  }

  private static TourTicketEntity ticket(
      final Integer id, final TourDepartureEntity departure) {
    final TourTicketEntity ticket = new TourTicketEntity();
    ticket.setId(id);
    ticket.setQuantity(5);
    ticket.setUnitPrice(new BigDecimal("45.00"));
    ticket.setDeparture(departure);
    return ticket;
  }
}
