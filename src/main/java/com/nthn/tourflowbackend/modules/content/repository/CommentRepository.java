package com.nthn.tourflowbackend.modules.content.repository;

import com.nthn.tourflowbackend.modules.content.model.Comment;
import java.util.List;
import java.util.Optional;

public interface CommentRepository {

  void deleteById(Integer id);

  List<Comment> findAllByAccountIdOrderByCreatedDateDesc(Integer accountId);

  List<Comment> findAllByNewsIdOrderByCreatedDateDesc(Integer newsId);

  Optional<Comment> findById(Integer id);

  Comment save(Comment comment);
}
