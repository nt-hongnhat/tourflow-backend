package com.nthn.tourflowbackend.modules.content.repository.impl;

import com.nthn.tourflowbackend.modules.content.entity.CommentEntity;
import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import com.nthn.tourflowbackend.modules.content.model.Comment;
import com.nthn.tourflowbackend.modules.content.repository.CommentRepository;
import com.nthn.tourflowbackend.modules.content.repository.jpa.CommentJpaRepository;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CommentRepositoryImpl implements CommentRepository {

  private final CommentJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByNewsId(final Integer newsId) {
    return jpaRepository.existsByNews_Id(newsId);
  }

  @Override
  public List<Comment> findAllByAccountIdOrderByCreatedDateDesc(
      final Integer accountId) {
    return jpaRepository
        .findAllByAccount_IdOrderByCreatedDateDesc(accountId)
        .stream()
        .map(Comment.class::cast)
        .toList();
  }

  @Override
  public List<Comment> findAllByNewsIdOrderByCreatedDateDesc(
      final Integer newsId) {
    return jpaRepository.findAllByNews_IdOrderByCreatedDateDesc(newsId).stream()
        .map(Comment.class::cast)
        .toList();
  }

  @Override
  public Page<Comment> findPageByNewsId(
      final Integer newsId, final Pageable pageable) {
    return jpaRepository
        .findAllByNews_IdOrderByCreatedDateDesc(newsId, pageable)
        .map(Comment.class::cast);
  }

  @Override
  public Optional<Comment> findById(final Integer id) {
    return jpaRepository.findById(id).map(Comment.class::cast);
  }

  @Override
  public Comment save(final Comment comment) {
    return jpaRepository.save(toEntity(comment));
  }

  private CommentEntity toEntity(final Comment comment) {
    if (comment instanceof final CommentEntity entity) {
      return entity;
    }
    final CommentEntity entity = new CommentEntity();
    entity.setId(comment.getId());
    switch (comment.getNews()) {
      case final NewsEntity news -> entity.setNews(news);
      case null, default -> {}
    }
    if (comment.getAccount() instanceof final AccountEntity account) {
      entity.setAccount(account);
    }
    entity.setContent(comment.getContent());
    entity.setRating(comment.getRating());
    entity.setCreatedDate(comment.getCreatedDate().orElse(LocalDateTime.now()));
    return entity;
  }
}
