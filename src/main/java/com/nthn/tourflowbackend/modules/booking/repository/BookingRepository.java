package com.nthn.tourflowbackend.modules.booking.repository;

import com.nthn.tourflowbackend.modules.booking.model.Booking;
import java.util.List;
import java.util.Optional;

public interface BookingRepository {

  void deleteById(Integer id);

  List<Booking> findAll();

  List<Booking> findAllByCustomerId(Integer customerId);

  List<Booking> findAllByPaymentStatus(String paymentStatus);

  Optional<Booking> findById(Integer id);

  Booking save(Booking booking);
}
