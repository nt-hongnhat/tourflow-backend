package com.nthn.tourflowbackend.modules.location.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.location.model.District;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.location.model.PlaceImage;
import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourDestination;
import jakarta.persistence.*;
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
@Table(name = "place")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class PlaceEntity extends BaseAuditEntity<Integer> implements Place {

  @Column(name = "address", length = 255)
  private String address;

  @OneToMany(mappedBy = "departurePlace", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourEntity> departureTours = new ArrayList<>();

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "district_id", nullable = false)
  private DistrictEntity district;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 255, nullable = false)
  private String name;
  @OneToMany(mappedBy = "destinationPlace", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourEntity> destinationTours = new ArrayList<>();
  @OneToMany(mappedBy = "place", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<PlaceImageEntity> placeImages = new ArrayList<>();
  @OneToMany(mappedBy = "place", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourDestinationEntity> tourDestinations = new ArrayList<>();

  @Override
  @SuppressWarnings("unchecked")
  public List<Tour> getDepartureTours() {
    return (List<Tour>) (List<?>) departureTours;
  }

  @Override
  public Place setDepartureTours(final List<Tour> departureTours) {
    this.departureTours =
        departureTours == null
            ? new ArrayList<>()
            : departureTours.stream()
                .map(TourEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<Tour> getDestinationTours() {
    return (List<Tour>) (List<?>) destinationTours;
  }

  @Override
  public Place setDestinationTours(final List<Tour> destinationTours) {
    this.destinationTours =
        destinationTours == null
            ? new ArrayList<>()
            : destinationTours.stream()
                .map(TourEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  public Place setDistrict(final District district) {
    this.district = (DistrictEntity) district;
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<PlaceImage> getPlaceImages() {
    return (List<PlaceImage>) (List<?>) placeImages;
  }

  @Override
  public Place setPlaceImages(final List<PlaceImage> placeImages) {
    this.placeImages =
        placeImages == null
            ? new ArrayList<>()
            : placeImages.stream()
                .map(PlaceImageEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<TourDestination> getTourDestinations() {
    return (List<TourDestination>) (List<?>) tourDestinations;
  }

  @Override
  public Place setTourDestinations(
      final List<TourDestination> tourDestinations) {
    this.tourDestinations =
        tourDestinations == null
            ? new ArrayList<>()
            : tourDestinations.stream()
                .map(TourDestinationEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
