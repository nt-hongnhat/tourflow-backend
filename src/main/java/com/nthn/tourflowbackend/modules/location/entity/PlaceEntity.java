package com.nthn.tourflowbackend.modules.location.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.location.model.District;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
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
  public Place setDistrict(final District district) {
    this.district = (DistrictEntity) district;
    return this;
  }
}
