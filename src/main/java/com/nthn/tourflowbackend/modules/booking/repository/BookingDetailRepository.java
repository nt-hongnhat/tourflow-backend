package com.nthn.tourflowbackend.modules.booking.repository;

import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookingDetailRepository {

  List<BookingDetail> findAllByBookingId(Integer bookingId);

  List<BookingDetail> findAllByTourTicketId(Integer tourTicketId);

  Optional<BookingDetail> findById(Integer id);

  /** Returns active details for a booking in the requested page. */
  Page<BookingDetail> findPageByBookingId(Integer bookingId, Pageable pageable);

  BookingDetail save(BookingDetail detail);

  List<BookingDetail> saveAll(Iterable<BookingDetail> details);
}
