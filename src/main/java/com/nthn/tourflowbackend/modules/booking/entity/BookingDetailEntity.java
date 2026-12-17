package com.nthn.tourflowbackend.modules.booking.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "booking_detail")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class BookingDetailEntity extends BaseAuditEntity<Integer>
    implements BookingDetail {

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "booking_id", nullable = false)
  private BookingEntity booking;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "quantity", nullable = false)
  private Integer quantity;

  @Column(
      name = "surcharge_amount",
      precision = 18,
      scale = 2,
      nullable = false)
  private BigDecimal surchargeAmount;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tour_ticket_id", nullable = false)
  private TourTicketEntity tourTicket;

  @Column(name = "unit_price", precision = 18, scale = 2, nullable = false)
  private BigDecimal unitPrice;

  @Override
  public BookingDetail setBooking(final Booking booking) {
    this.booking = (BookingEntity) booking;
    return this;
  }

  @Override
  public BookingDetail setTourTicket(final TourTicket tourTicket) {
    this.tourTicket = (TourTicketEntity) tourTicket;
    return this;
  }
}
