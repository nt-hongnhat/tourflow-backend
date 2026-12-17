package com.nthn.tourflowbackend.modules.location.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.location.model.District;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.location.model.Province;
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
@Table(name = "district")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class DistrictEntity extends BaseAuditEntity<Integer>
    implements District {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @OneToMany(mappedBy = "district", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<PlaceEntity> places = new ArrayList<>();

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "province_id", nullable = false)
  private ProvinceEntity province;

  @Override
  public District setProvince(final Province province) {
    this.province = (ProvinceEntity) province;
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<Place> getPlaces() {
    return (List<Place>) (List<?>) places;
  }

  @Override
  public District setPlaces(final List<Place> places) {
    this.places =
        places == null
            ? new ArrayList<>()
            : places.stream()
                .map(PlaceEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
