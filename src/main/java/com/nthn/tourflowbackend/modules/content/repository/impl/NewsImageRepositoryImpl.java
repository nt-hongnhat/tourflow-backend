package com.nthn.tourflowbackend.modules.content.repository.impl;

import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import com.nthn.tourflowbackend.modules.content.entity.NewsImageEntity;
import com.nthn.tourflowbackend.modules.content.model.NewsImage;
import com.nthn.tourflowbackend.modules.content.repository.NewsImageRepository;
import com.nthn.tourflowbackend.modules.content.repository.jpa.NewsImageJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class NewsImageRepositoryImpl implements NewsImageRepository {

  private final NewsImageJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByNewsId(final Integer newsId) {
    return jpaRepository.existsByNews_Id(newsId);
  }

  @Override
  public List<NewsImage> findAllByNewsIdOrderBySortOrder(final Integer newsId) {
    return jpaRepository.findAllByNews_IdOrderBySortOrderAsc(newsId).stream()
        .map(NewsImage.class::cast)
        .toList();
  }

  @Override
  public Page<NewsImage> findPageByNewsId(
      final Integer newsId, final Pageable pageable) {
    return jpaRepository
        .findAllByNews_IdOrderBySortOrderAsc(newsId, pageable)
        .map(NewsImage.class::cast);
  }

  @Override
  public Optional<NewsImage> findById(final Integer id) {
    return jpaRepository.findById(id).map(img -> img);
  }

  @Override
  public NewsImage save(final NewsImage newsImage) {
    return jpaRepository.save(toEntity(newsImage));
  }

  private static NewsImageEntity toEntity(final NewsImage img) {
    if (img instanceof final NewsImageEntity entity) {
      return entity;
    }
    final NewsImageEntity entity = new NewsImageEntity();
    entity.setId(img.getId());
    if (img.getNews() instanceof final NewsEntity news) {
      entity.setNews(news);
    }
    entity.setImageUrl(img.getImageUrl());
    entity.setSortOrder(img.getSortOrder());
    return entity;
  }
}
