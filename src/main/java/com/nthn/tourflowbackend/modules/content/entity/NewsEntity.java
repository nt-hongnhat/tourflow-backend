package com.nthn.tourflowbackend.modules.content.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "news")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class NewsEntity extends BaseAuditEntity<Integer> implements News {

  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "likes", nullable = false)
  private Integer likes;

  @Column(name = "title", length = 255, nullable = false)
  private String title;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tour_group_id")
  private TourGroupEntity tourGroup;

  @Column(name = "views", nullable = false)
  private Integer views;

  @Override
  public News setTourGroup(final TourGroup tourGroup) {
    this.tourGroup = (TourGroupEntity) tourGroup;
    return this;
  }
}
