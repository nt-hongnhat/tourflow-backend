package com.nthn.tourflowbackend.modules.content.repository;

import com.nthn.tourflowbackend.modules.content.model.News;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NewsRepository {

  void deleteById(Integer id);

  List<News> findAll();

  List<News> findAllActiveOrderByCreatedDateDesc();

  List<News> findAllByTourGroupIdOrderByCreatedDateDesc(Integer tourGroupId);

  Optional<News> findById(Integer id);

  News save(News news);

  Page<News> searchActive(Integer tourGroupId, String title, Pageable pageable);
}
