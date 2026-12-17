package com.nthn.tourflowbackend.modules.tour.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.content.entity.FeedbackEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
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

  @OneToMany(mappedBy = "tour", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourDepartureEntity> departures = new ArrayList<>();

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "destination_place_id")
  private PlaceEntity destinationPlace;

  @OneToMany(mappedBy = "tour", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<FeedbackEntity> feedbacks = new ArrayList<>();

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 255, nullable = false)
  private String name;

  @Column(name = "nights", nullable = false)
  private Integer nights;

  @OneToMany(mappedBy = "tour", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourDestinationEntity> tourDestinations = new ArrayList<>();

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tour_group_id", nullable = false)
  private TourGroupEntity tourGroup;

  @OneToMany(mappedBy = "tour", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourImageEntity> tourImages = new ArrayList<>();

  @OneToMany(mappedBy = "tour", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourScheduleEntity> tourSchedules = new ArrayList<>();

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
