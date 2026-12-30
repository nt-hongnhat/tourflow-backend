package com.nthn.tourflowbackend.modules.content.repository;

import com.nthn.tourflowbackend.modules.content.model.Comment;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentRepository {

  void deleteById(Integer id);

  boolean existsByNewsId(Integer newsId);

  List<Comment> findAllByAccountIdOrderByCreatedDateDesc(Integer accountId);

  List<Comment> findAllByNewsIdOrderByCreatedDateDesc(Integer newsId);

  Optional<Comment> findById(Integer id);

  Page<Comment> findPageByNewsId(Integer newsId, Pageable pageable);

  Comment save(Comment comment);
}
