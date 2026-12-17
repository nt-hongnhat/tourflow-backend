package com.nthn.tourflowbackend.modules.tour.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourDestination;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "tour_destination")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class TourDestinationEntity extends BaseAuditEntity<TourDestinationId>
    implements TourDestination {

  @EmbeddedId private TourDestinationId id;

  @MapsId("placeId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "place_id", nullable = false)
  private PlaceEntity place;

  @MapsId("tourId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tour_id", nullable = false)
  private TourEntity tour;

  @Column(name = "visit_order")
  private Integer visitOrder;

  @Override
  public TourDestination setPlace(final Place place) {
    this.place = (PlaceEntity) place;
    return this;
  }

  @Override
  public TourDestination setTour(final Tour tour) {
    this.tour = (TourEntity) tour;
    return this;
  }
}
