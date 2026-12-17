package com.nthn.tourflowbackend.modules.booking.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import com.nthn.tourflowbackend.modules.profile.model.Customer;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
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

  @OneToMany(mappedBy = "booking", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<BookingDetailEntity> bookingDetails = new ArrayList<>();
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
  @SuppressWarnings("unchecked")
  public List<BookingDetail> getBookingDetails() {
    return (List<BookingDetail>) (List<?>) bookingDetails;
  }

  @Override
  public Booking setBookingDetails(final List<BookingDetail> bookingDetails) {
    this.bookingDetails =
        bookingDetails == null
            ? new ArrayList<>()
            : bookingDetails.stream()
                .map(BookingDetailEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  public Booking setCustomer(final Customer customer) {
    this.customer = (CustomerEntity) customer;
    return this;
  }
}
