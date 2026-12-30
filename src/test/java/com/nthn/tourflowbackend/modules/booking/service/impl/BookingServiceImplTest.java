package com.nthn.tourflowbackend.modules.booking.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.modules.booking.dto.BookingCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingResponse;
import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import com.nthn.tourflowbackend.modules.booking.mapper.BookingMapper;
import com.nthn.tourflowbackend.modules.booking.repository.BookingDetailRepository;
import com.nthn.tourflowbackend.modules.booking.repository.BookingRepository;
import com.nthn.tourflowbackend.modules.booking.service.BookingDetailService;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import com.nthn.tourflowbackend.modules.profile.repository.CustomerRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookingServiceImplTest {

  @Mock private BookingDetailRepository bookingDetailRepository;
  @Mock private BookingDetailService bookingDetailService;
  @Mock private BookingMapper bookingMapper;
  @Mock private BookingRepository bookingRepository;
  @Mock private CustomerRepository customerRepository;
  private BookingServiceImpl service;

  @Test
  void createBookingRejectsClientSuppliedPaidStatus() {
    final CustomerEntity customer =
        new CustomerEntity().setId(7).setActive(true);
    when(customerRepository.findByAccountId(19))
        .thenReturn(Optional.of(customer));

    assertThrows(
        InvalidStateException.class,
        () -> service.createBooking(request(7, "PAID"), 19));

    verify(bookingRepository, never()).save(any());
  }

  @Test
  void createBookingRejectsCustomerIdThatDoesNotBelongToCaller() {
    final CustomerEntity customer =
        new CustomerEntity().setId(7).setActive(true);
    when(customerRepository.findByAccountId(19))
        .thenReturn(Optional.of(customer));

    assertThrows(
        ForbiddenOperationException.class,
        () -> service.createBooking(request(8, "PENDING"), 19));

    verify(bookingRepository, never()).save(any());
    verify(bookingDetailService, never()).createDetails(any(), anyList());
  }

  @Test
  void createBookingUsesPendingStatusAndPersistsOwnedDetails() {
    final BookingCreateRequest request = request(7, "PENDING");
    final CustomerEntity customer =
        new CustomerEntity().setId(7).setActive(true);
    final BookingEntity booking = new BookingEntity().setId(41);
    final BookingResponse response =
        new BookingResponse(
            41,
            7,
            request.bookingDate(),
            null,
            "PENDING",
            List.of(),
            null,
            null);
    when(customerRepository.findByAccountId(19))
        .thenReturn(Optional.of(customer));
    when(bookingMapper.toEntity(request)).thenReturn(booking);
    when(bookingRepository.save(booking)).thenReturn(booking);
    when(bookingDetailRepository.findAllByBookingId(41)).thenReturn(List.of());
    when(bookingMapper.toResponse(eq(booking), anyList())).thenReturn(response);

    assertEquals(response, service.createBooking(request, 19));

    assertEquals("PENDING", booking.getPaymentStatus());
    verify(bookingDetailService).createDetails(booking, request.items());
    verify(bookingRepository).save(booking);
  }

  @BeforeEach
  void setUp() {
    service =
        new BookingServiceImpl(
            bookingDetailRepository,
            bookingDetailService,
            bookingMapper,
            bookingRepository,
            customerRepository);
  }

  private static BookingCreateRequest request(
      final Integer customerId, final String paymentStatus) {
    return new BookingCreateRequest(
        customerId,
        LocalDateTime.parse("2026-07-01T10:00:00"),
        null,
        paymentStatus,
        List.of(new BookingDetailCreateRequest(12, 2)));
  }
}
