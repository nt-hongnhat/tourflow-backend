package com.nthn.tourflowbackend.modules.content.repository.impl;

import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import com.nthn.tourflowbackend.modules.content.repository.jpa.NewsJpaRepository;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class NewsRepositoryImpl implements NewsRepository {

  private final NewsJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<News> findAll() {
    return jpaRepository.findAll().stream().map(n -> (News) n).toList();
  }

  @Override
  public List<News> findAllActiveOrderByCreatedDateDesc() {
    return jpaRepository.findAllByActiveTrueOrderByCreatedDateDesc().stream()
        .map(News.class::cast)
        .toList();
  }

  @Override
  public Page<News> searchActive(
      final Integer tourGroupId, final String title, final Pageable pageable) {
    return jpaRepository
        .searchActive(tourGroupId, title, pageable)
        .map(News.class::cast);
  }

  @Override
  public List<News> findAllByTourGroupIdOrderByCreatedDateDesc(
      final Integer tourGroupId) {
    return jpaRepository
        .findAllByTourGroup_IdOrderByCreatedDateDesc(tourGroupId)
        .stream()
        .map(News.class::cast)
        .toList();
  }

  @Override
  public Optional<News> findById(final Integer id) {
    return jpaRepository.findById(id).map(News.class::cast);
  }

  @Override
  public News save(final News news) {
    return jpaRepository.save(toEntity(news));
  }

  private static NewsEntity toEntity(final News news) {
    if (news instanceof final NewsEntity entity) {
      return entity;
    }
    final NewsEntity entity = new NewsEntity();
    entity.setId(news.getId());
    if (news.getTourGroup() instanceof final TourGroupEntity group) {
      entity.setTourGroup(group);
    }
    entity.setTitle(news.getTitle());
    entity.setDescription(news.getDescription());
    entity.setCreatedDate(news.getCreatedDate().orElse(LocalDateTime.now()));
    entity.setViews(news.getViews());
    entity.setLikes(news.getLikes());
    entity.setActive(news.getActive());
    return entity;
  }
}
