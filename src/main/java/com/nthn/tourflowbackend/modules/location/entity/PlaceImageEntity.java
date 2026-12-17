package com.nthn.tourflowbackend.modules.location.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.location.model.PlaceImage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "place_image")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class PlaceImageEntity extends BaseAuditEntity<Integer>
    implements PlaceImage {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "image_url", length = 500, nullable = false)
  private String imageUrl;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "place_id", nullable = false)
  private PlaceEntity place;

  @Column(name = "sort_order")
  private Integer sortOrder;

  @Override
  public PlaceImage setPlace(final Place place) {
    this.place = (PlaceEntity) place;
    return this;
  }
}
