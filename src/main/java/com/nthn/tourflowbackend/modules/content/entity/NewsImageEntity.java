package com.nthn.tourflowbackend.modules.content.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.content.model.NewsImage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "news_image")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class NewsImageEntity extends BaseAuditEntity<Integer>
    implements NewsImage {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "image_url", length = 500, nullable = false)
  private String imageUrl;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "news_id", nullable = false)
  private NewsEntity news;

  @Column(name = "sort_order")
  private Integer sortOrder;

  @Override
  public NewsImage setNews(final News news) {
    this.news = (NewsEntity) news;
    return this;
  }
}
