package com.nthn.tourflowbackend.modules.content.repository;

import com.nthn.tourflowbackend.modules.content.model.NewsImage;
import java.util.List;
import java.util.Optional;

public interface NewsImageRepository {

  void deleteById(Integer id);

  List<NewsImage> findAllByNewsIdOrderBySortOrder(Integer newsId);

  Optional<NewsImage> findById(Integer id);

  NewsImage save(NewsImage newsImage);
}
