package com.nthn.tourflowbackend.modules.booking.repository.jpa;

import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingJpaRepository
    extends JpaRepository<BookingEntity, Integer> {

  List<BookingEntity> findAllByCustomer_IdOrderByBookingDateDesc(
      Integer customerId);

  List<BookingEntity> findAllByPaymentStatus(String paymentStatus);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT b FROM BookingEntity b WHERE b.id = :id")
  Optional<BookingEntity> findByIdForUpdate(@Param("id") Integer id);

  @Query(
      "SELECT b FROM BookingEntity b WHERE "
          + "(:customerId IS NULL OR b.customer.id = :customerId) AND "
          + "(:accountId IS NULL OR b.customer.account.id = :accountId) AND "
          + "(:paymentStatus IS NULL OR b.paymentStatus = :paymentStatus)")
  Page<BookingEntity> search(
      @Param("customerId") Integer customerId,
      @Param("accountId") Integer accountId,
      @Param("paymentStatus") String paymentStatus,
      Pageable pageable);
}
