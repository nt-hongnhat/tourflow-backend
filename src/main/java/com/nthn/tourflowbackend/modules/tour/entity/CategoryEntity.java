package com.nthn.tourflowbackend.modules.tour.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.tour.model.Category;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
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
@Table(name = "category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class CategoryEntity extends BaseAuditEntity<Integer>
    implements Category {

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @Column(name = "slug", length = 120, nullable = false)
  private String slug;

  @OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourGroupEntity> tourGroups = new ArrayList<>();

  @Override
  @SuppressWarnings("unchecked")
  public List<TourGroup> getTourGroups() {
    return (List<TourGroup>) (List<?>) tourGroups;
  }

  @Override
  public Category setTourGroups(final List<TourGroup> tourGroups) {
    this.tourGroups =
        tourGroups == null
            ? new ArrayList<>()
            : tourGroups.stream()
                .map(TourGroupEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
