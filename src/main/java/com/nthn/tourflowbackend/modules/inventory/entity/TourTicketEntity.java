package com.nthn.tourflowbackend.modules.inventory.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.booking.entity.BookingDetailEntity;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import jakarta.persistence.*;
import java.math.BigDecimal;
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
@Table(name = "tour_ticket")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class TourTicketEntity extends BaseAuditEntity<Integer>
    implements TourTicket {

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "agency_id", nullable = false)
  private AgencyEntity agency;

  @OneToMany(mappedBy = "tourTicket", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<BookingDetailEntity> bookingDetails = new ArrayList<>();

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "departure_id", nullable = false)
  private TourDepartureEntity departure;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 255, nullable = false)
  private String name;

  @Column(name = "price_group", length = 100)
  private String priceGroup;

  @Column(name = "quantity", nullable = false)
  private Integer quantity;

  @OneToMany(mappedBy = "tourTicket", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TicketSurchargeEntity> ticketSurcharges = new ArrayList<>();

  @Column(name = "unit_price", precision = 18, scale = 2, nullable = false)
  private BigDecimal unitPrice;

  @Override
  public TourTicket setAgency(final Agency agency) {
    this.agency = (AgencyEntity) agency;
    return this;
  }

  @Override
  public TourTicket setDeparture(final TourDeparture departure) {
    this.departure = (TourDepartureEntity) departure;
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<BookingDetail> getBookingDetails() {
    return (List<BookingDetail>) (List<?>) bookingDetails;
  }

  @Override
  public TourTicket setBookingDetails(
      final List<BookingDetail> bookingDetails) {
    this.bookingDetails =
        bookingDetails == null
            ? new ArrayList<>()
            : bookingDetails.stream()
                .map(BookingDetailEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<TicketSurcharge> getTicketSurcharges() {
    return (List<TicketSurcharge>) (List<?>) ticketSurcharges;
  }

  @Override
  public TourTicket setTicketSurcharges(
      final List<TicketSurcharge> ticketSurcharges) {
    this.ticketSurcharges =
        ticketSurcharges == null
            ? new ArrayList<>()
            : ticketSurcharges.stream()
                .map(TicketSurchargeEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
