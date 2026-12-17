package com.nthn.tourflowbackend.modules.booking.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import com.nthn.tourflowbackend.modules.profile.model.Customer;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "booking")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class BookingEntity extends BaseAuditEntity<Integer> implements Booking {

  @Column(name = "booking_date", nullable = false)
  private LocalDateTime bookingDate;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "customer_id", nullable = false)
  private CustomerEntity customer;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "note", length = 500)
  private String note;

  @Column(name = "payment_status", length = 30, nullable = false)
  private String paymentStatus;

  @Override
  public Booking setCustomer(final Customer customer) {
    this.customer = (CustomerEntity) customer;
    return this;
  }
}
