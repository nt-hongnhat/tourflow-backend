package com.nthn.tourflowbackend.modules.tour.repository.impl;

import com.nthn.tourflowbackend.modules.tour.entity.CategoryEntity;
import com.nthn.tourflowbackend.modules.tour.model.Category;
import com.nthn.tourflowbackend.modules.tour.repository.CategoryRepository;
import com.nthn.tourflowbackend.modules.tour.repository.jpa.CategoryJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CategoryRepositoryImpl implements CategoryRepository {

  private final CategoryJpaRepository jpaRepository;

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
  public List<Category> findAll() {
    return jpaRepository.findAll().stream().map(c -> (Category) c).toList();
  }

  @Override
  public Optional<Category> findById(final Integer id) {
    return jpaRepository.findById(id).map(c -> c);
  }

  @Override
  public Optional<Category> findBySlug(final String slug) {
    return jpaRepository.findBySlug(slug).map(c -> c);
  }

  @Override
  public Category save(final Category category) {
    return jpaRepository.save(toEntity(category));
  }

  @Override
  public Page<Category> search(
      final String name, final String slug, final Pageable pageable) {
    return jpaRepository.search(name, slug, pageable).map(Category.class::cast);
  }

  private static CategoryEntity toEntity(final Category category) {
    if (category instanceof final CategoryEntity entity) {
      return entity;
    }
    final CategoryEntity entity = new CategoryEntity();
    entity.setId(category.getId());
    entity.setName(category.getName());
    entity.setSlug(category.getSlug());
    entity.setDescription(category.getDescription());
    return entity;
  }
}
