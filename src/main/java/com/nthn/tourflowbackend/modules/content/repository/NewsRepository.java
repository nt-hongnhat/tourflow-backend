package com.nthn.tourflowbackend.modules.content.repository;

import com.nthn.tourflowbackend.modules.content.model.News;
import java.util.List;
import java.util.Optional;

public interface NewsRepository {

  void deleteById(Integer id);

  List<News> findAll();

  List<News> findAllActiveOrderByCreatedDateDesc();

  List<News> findAllByTourGroupIdOrderByCreatedDateDesc(Integer tourGroupId);

  Optional<News> findById(Integer id);

  News save(News news);
}
