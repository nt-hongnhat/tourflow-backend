package com.nthn.tourflowbackend.modules.booking.repository;

import com.nthn.tourflowbackend.modules.booking.model.Booking;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookingRepository {

  List<Booking> findAll();

  List<Booking> findAllByCustomerId(Integer customerId);

  List<Booking> findAllByPaymentStatus(String paymentStatus);

  Optional<Booking> findById(Integer id);

  /** Loads an active booking under a write lock for lifecycle mutations. */
  Optional<Booking> findByIdForUpdate(Integer id);

  /**
   * Searches active bookings using optional customer, account, and status
   * filters.
   */
  Page<Booking> search(
      Integer customerId,
      Integer accountId,
      String paymentStatus,
      Pageable pageable);

  Booking save(Booking booking);
}
