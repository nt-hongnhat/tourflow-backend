package com.nthn.tourflowbackend.modules.booking.repository.jpa;

import com.nthn.tourflowbackend.modules.booking.entity.BookingDetailEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingDetailJpaRepository
    extends JpaRepository<BookingDetailEntity, Integer> {

  List<BookingDetailEntity> findAllByBooking_Id(Integer bookingId);

  List<BookingDetailEntity> findAllByTourTicket_Id(Integer tourTicketId);

  Page<BookingDetailEntity> findAllByBooking_IdOrderByIdAsc(
      Integer bookingId, Pageable pageable);
}
