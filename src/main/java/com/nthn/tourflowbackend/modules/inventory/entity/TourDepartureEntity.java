package com.nthn.tourflowbackend.modules.inventory.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import jakarta.persistence.*;
import java.time.LocalDate;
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
@Table(name = "tour_departure")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class TourDepartureEntity extends BaseAuditEntity<Integer>
    implements TourDeparture {

  @Column(name = "available_slot", nullable = false)
  private Integer availableSlot;

  @Column(name = "departure_date", nullable = false)
  private LocalDate departureDate;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "max_slot", nullable = false)
  private Integer maxSlot;

  @Column(name = "return_date", nullable = false)
  private LocalDate returnDate;

  @Column(name = "status", length = 30, nullable = false)
  private String status;

  @OneToMany(mappedBy = "departure", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourTicketEntity> tourTickets = new ArrayList<>();

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tour_id", nullable = false)
  private TourEntity tour;

  @Override
  @SuppressWarnings("unchecked")
  public List<TourTicket> getTourTickets() {
    return (List<TourTicket>) (List<?>) tourTickets;
  }

  @Override
  public TourDeparture setTourTickets(final List<TourTicket> tourTickets) {
    this.tourTickets =
        tourTickets == null
            ? new ArrayList<>()
            : tourTickets.stream()
                .map(TourTicketEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  public TourDeparture setTour(final Tour tour) {
    this.tour = (TourEntity) tour;
    return this;
  }
}
