package com.nthn.tourflowbackend.modules.booking.repository.jpa;

import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingJpaRepository
    extends JpaRepository<BookingEntity, Integer> {

  List<BookingEntity> findAllByCustomer_IdOrderByBookingDateDesc(
      Integer customerId);

  List<BookingEntity> findAllByPaymentStatus(String paymentStatus);
}
