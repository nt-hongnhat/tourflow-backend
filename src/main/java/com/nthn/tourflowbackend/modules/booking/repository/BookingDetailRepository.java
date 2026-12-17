package com.nthn.tourflowbackend.modules.booking.repository;

import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import java.util.List;
import java.util.Optional;

public interface BookingDetailRepository {

  void deleteById(Integer id);

  List<BookingDetail> findAllByBookingId(Integer bookingId);

  List<BookingDetail> findAllByTourTicketId(Integer tourTicketId);

  Optional<BookingDetail> findById(Integer id);

  BookingDetail save(BookingDetail detail);

  List<BookingDetail> saveAll(Iterable<BookingDetail> details);
}
