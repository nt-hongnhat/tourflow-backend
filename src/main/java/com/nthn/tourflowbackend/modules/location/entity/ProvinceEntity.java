package com.nthn.tourflowbackend.modules.location.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.location.model.District;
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
@Table(name = "province")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class ProvinceEntity extends BaseAuditEntity<Integer>
    implements Province {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @OneToMany(mappedBy = "province", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<DistrictEntity> districts = new ArrayList<>();

  @Override
  @SuppressWarnings("unchecked")
  public List<District> getDistricts() {
    return (List<District>) (List<?>) districts;
  }

  @Override
  public Province setDistricts(final List<District> districts) {
    this.districts =
        districts == null
            ? new ArrayList<>()
            : districts.stream()
                .map(DistrictEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
