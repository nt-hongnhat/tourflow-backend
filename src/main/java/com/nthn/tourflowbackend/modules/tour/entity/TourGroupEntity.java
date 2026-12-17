package com.nthn.tourflowbackend.modules.tour.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.tour.model.Category;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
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
@Table(name = "tour_group")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class TourGroupEntity extends BaseAuditEntity<Integer>
    implements TourGroup {

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "category_id", nullable = false)
  private CategoryEntity category;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @OneToMany(mappedBy = "tourGroup", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<NewsEntity> news = new ArrayList<>();

  @Column(name = "slug", length = 120, nullable = false)
  private String slug;

  @OneToMany(mappedBy = "tourGroup", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourEntity> tours = new ArrayList<>();

  @Override
  public TourGroup setCategory(final Category category) {
    this.category = (CategoryEntity) category;
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<News> getNews() {
    return (List<News>) (List<?>) news;
  }

  @Override
  public TourGroup setNews(final List<News> news) {
    this.news =
        news == null
            ? new ArrayList<>()
            : news.stream()
                .map(NewsEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<Tour> getTours() {
    return (List<Tour>) (List<?>) tours;
  }

  @Override
  public TourGroup setTours(final List<Tour> tours) {
    this.tours =
        tours == null
            ? new ArrayList<>()
            : tours.stream()
                .map(TourEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
