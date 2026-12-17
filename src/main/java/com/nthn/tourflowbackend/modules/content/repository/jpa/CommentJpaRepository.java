package com.nthn.tourflowbackend.modules.content.repository.jpa;

import com.nthn.tourflowbackend.modules.content.entity.CommentEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentJpaRepository
    extends JpaRepository<CommentEntity, Integer> {

  List<CommentEntity> findAllByAccount_IdOrderByCreatedDateDesc(
      Integer accountId);

  List<CommentEntity> findAllByNews_IdOrderByCreatedDateDesc(Integer newsId);
}
