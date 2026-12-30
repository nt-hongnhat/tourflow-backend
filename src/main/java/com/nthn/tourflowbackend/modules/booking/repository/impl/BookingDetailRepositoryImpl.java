package com.nthn.tourflowbackend.modules.booking.repository.impl;

import com.nthn.tourflowbackend.modules.booking.entity.BookingDetailEntity;
import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.booking.repository.BookingDetailRepository;
import com.nthn.tourflowbackend.modules.booking.repository.jpa.BookingDetailJpaRepository;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class BookingDetailRepositoryImpl implements BookingDetailRepository {

  private final BookingDetailJpaRepository jpaRepository;

  @Override
  public List<BookingDetail> findAllByBookingId(final Integer bookingId) {
    return jpaRepository.findAllByBooking_Id(bookingId).stream()
        .map(d -> (BookingDetail) d)
        .toList();
  }

  @Override
  public List<BookingDetail> findAllByTourTicketId(final Integer tourTicketId) {
    return jpaRepository.findAllByTourTicket_Id(tourTicketId).stream()
        .map(d -> (BookingDetail) d)
        .toList();
  }

  @Override
  public Optional<BookingDetail> findById(final Integer id) {
    return jpaRepository.findById(id).map(d -> d);
  }

  @Override
  public Page<BookingDetail> findPageByBookingId(
      final Integer bookingId, final Pageable pageable) {
    return jpaRepository
        .findAllByBooking_IdOrderByIdAsc(bookingId, pageable)
        .map(BookingDetail.class::cast);
  }

  @Override
  public BookingDetail save(final BookingDetail detail) {
    return jpaRepository.save(toEntity(detail));
  }

  @Override
  public List<BookingDetail> saveAll(final Iterable<BookingDetail> details) {
    final List<BookingDetailEntity> entities =
        StreamSupport.stream(details.spliterator(), false)
            .map(BookingDetailRepositoryImpl::toEntity)
            .toList();
    return jpaRepository.saveAll(entities).stream()
        .map(d -> (BookingDetail) d)
        .toList();
  }

  private static BookingDetailEntity toEntity(final BookingDetail detail) {
    if (detail instanceof final BookingDetailEntity entity) {
      return entity;
    }
    final BookingDetailEntity entity = new BookingDetailEntity();
    entity.setId(detail.getId());
    switch (detail.getBooking()) {
      case final BookingEntity booking -> entity.setBooking(booking);
      case null, default -> {}
    }
    if (detail.getTourTicket() instanceof final TourTicketEntity ticket) {
      entity.setTourTicket(ticket);
    }
    entity.setQuantity(detail.getQuantity());
    entity.setUnitPrice(detail.getUnitPrice());
    entity.setSurchargeAmount(detail.getSurchargeAmount());
    return entity;
  }
}
