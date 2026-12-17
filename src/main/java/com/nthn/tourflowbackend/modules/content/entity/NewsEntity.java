package com.nthn.tourflowbackend.modules.content.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.content.model.Comment;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.content.model.NewsImage;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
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

  @OneToMany(mappedBy = "news", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<CommentEntity> comments = new ArrayList<>();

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

  @OneToMany(mappedBy = "news", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<NewsImageEntity> images = new ArrayList<>();

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tour_group_id")
  private TourGroupEntity tourGroup;

  @Column(name = "views", nullable = false)
  private Integer views;

  @Override
  @SuppressWarnings("unchecked")
  public List<Comment> getComments() {
    return (List<Comment>) (List<?>) comments;
  }

  @Override
  public News setComments(final List<Comment> comments) {
    this.comments =
        comments == null
            ? new ArrayList<>()
            : comments.stream()
                .map(CommentEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<NewsImage> getImages() {
    return (List<NewsImage>) (List<?>) images;
  }

  @Override
  public News setImages(final List<NewsImage> images) {
    this.images =
        images == null
            ? new ArrayList<>()
            : images.stream()
                .map(NewsImageEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  public News setTourGroup(final TourGroup tourGroup) {
    this.tourGroup = (TourGroupEntity) tourGroup;
    return this;
  }
}
