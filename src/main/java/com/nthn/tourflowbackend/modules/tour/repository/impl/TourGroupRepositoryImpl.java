package com.nthn.tourflowbackend.modules.tour.repository.impl;

import com.nthn.tourflowbackend.modules.tour.entity.CategoryEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import com.nthn.tourflowbackend.modules.tour.repository.jpa.TourGroupJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TourGroupRepositoryImpl implements TourGroupRepository {

  private final TourGroupJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsBySlug(final String slug) {
    return jpaRepository.existsBySlug(slug);
  }

  @Override
  public boolean existsBySlugAndIdNot(final String slug, final Integer id) {
    return jpaRepository.existsBySlugAndIdNot(slug, id);
  }

  @Override
  public List<TourGroup> findAll() {
    return jpaRepository.findAll().stream().map(g -> (TourGroup) g).toList();
  }

  @Override
  public List<TourGroup> findAllByCategoryId(final Integer categoryId) {
    return jpaRepository.findAllByCategory_Id(categoryId).stream()
        .map(g -> (TourGroup) g)
        .toList();
  }

  @Override
  public Optional<TourGroup> findById(final Integer id) {
    return jpaRepository.findById(id).map(g -> g);
  }

  @Override
  public Optional<TourGroup> findBySlug(final String slug) {
    return jpaRepository.findBySlug(slug).map(g -> g);
  }

  @Override
  public TourGroup save(final TourGroup tourGroup) {
    return jpaRepository.save(toEntity(tourGroup));
  }

  @Override
  public Page<TourGroup> search(
      final Integer categoryId,
      final String name,
      final String slug,
      final Pageable pageable) {
    return jpaRepository
        .search(categoryId, name, slug, pageable)
        .map(TourGroup.class::cast);
  }

  private static TourGroupEntity toEntity(final TourGroup group) {
    if (group instanceof final TourGroupEntity entity) {
      return entity;
    }
    final TourGroupEntity entity = new TourGroupEntity();
    entity.setId(group.getId());
    if (group.getCategory() instanceof final CategoryEntity category) {
      entity.setCategory(category);
    }
    entity.setName(group.getName());
    entity.setSlug(group.getSlug());
    entity.setDescription(group.getDescription());
    return entity;
  }
}
