package com.nthn.tourflowbackend.modules.booking.repository.impl;

import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.booking.repository.BookingRepository;
import com.nthn.tourflowbackend.modules.booking.repository.jpa.BookingJpaRepository;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class BookingRepositoryImpl implements BookingRepository {

  private final BookingJpaRepository jpaRepository;

  @Override
  public List<Booking> findAll() {
    return jpaRepository.findAll().stream().map(b -> (Booking) b).toList();
  }

  @Override
  public List<Booking> findAllByCustomerId(final Integer customerId) {
    return jpaRepository
        .findAllByCustomer_IdOrderByBookingDateDesc(customerId)
        .stream()
        .map(b -> (Booking) b)
        .toList();
  }

  @Override
  public List<Booking> findAllByPaymentStatus(final String paymentStatus) {
    return jpaRepository.findAllByPaymentStatus(paymentStatus).stream()
        .map(b -> (Booking) b)
        .toList();
  }

  @Override
  public Optional<Booking> findById(final Integer id) {
    return jpaRepository.findById(id).map(b -> b);
  }

  @Override
  public Optional<Booking> findByIdForUpdate(final Integer id) {
    return jpaRepository.findByIdForUpdate(id).map(b -> b);
  }

  @Override
  public Page<Booking> search(
      final Integer customerId,
      final Integer accountId,
      final String paymentStatus,
      final Pageable pageable) {
    return jpaRepository
        .search(customerId, accountId, paymentStatus, pageable)
        .map(Booking.class::cast);
  }

  @Override
  public Booking save(final Booking booking) {
    return jpaRepository.save(toEntity(booking));
  }

  private static BookingEntity toEntity(final Booking booking) {
    if (booking instanceof final BookingEntity entity) {
      return entity;
    }
    final BookingEntity entity = new BookingEntity();
    entity.setId(booking.getId());
    if (booking.getCustomer() instanceof final CustomerEntity customer) {
      entity.setCustomer(customer);
    }
    entity.setBookingDate(booking.getBookingDate());
    entity.setPaymentStatus(booking.getPaymentStatus());
    entity.setNote(booking.getNote());
    return entity;
  }
}
