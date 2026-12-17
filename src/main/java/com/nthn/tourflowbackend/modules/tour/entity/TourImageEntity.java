package com.nthn.tourflowbackend.modules.tour.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourImage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "tour_image")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class TourImageEntity extends BaseAuditEntity<Integer>
    implements TourImage {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "image_url", length = 500, nullable = false)
  private String imageUrl;

  @Column(name = "sort_order")
  private Integer sortOrder;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tour_id", nullable = false)
  private TourEntity tour;

  @Override
  public TourImage setTour(final Tour tour) {
    this.tour = (TourEntity) tour;
    return this;
  }
}
