package com.nthn.tourflowbackend.modules.tour.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "tour")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class TourEntity extends BaseAuditEntity<Integer> implements Tour {

  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "days", nullable = false)
  private Integer days;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "departure_place_id")
  private PlaceEntity departurePlace;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "destination_place_id")
  private PlaceEntity destinationPlace;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 255, nullable = false)
  private String name;

  @Column(name = "nights", nullable = false)
  private Integer nights;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tour_group_id", nullable = false)
  private TourGroupEntity tourGroup;

  @Column(name = "transport", length = 100)
  private String transport;

  @Override
  public Tour setDeparturePlace(final Place departurePlace) {
    this.departurePlace = (PlaceEntity) departurePlace;
    return this;
  }

  @Override
  public Tour setDestinationPlace(final Place destinationPlace) {
    this.destinationPlace = (PlaceEntity) destinationPlace;
    return this;
  }

  @Override
  public Tour setTourGroup(final TourGroup tourGroup) {
    this.tourGroup = (TourGroupEntity) tourGroup;
    return this;
  }
}
