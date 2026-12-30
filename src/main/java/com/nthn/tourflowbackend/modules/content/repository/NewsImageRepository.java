package com.nthn.tourflowbackend.modules.content.repository;

import com.nthn.tourflowbackend.modules.content.model.NewsImage;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NewsImageRepository {

  void deleteById(Integer id);

  boolean existsByNewsId(Integer newsId);

  List<NewsImage> findAllByNewsIdOrderBySortOrder(Integer newsId);

  Optional<NewsImage> findById(Integer id);

  Page<NewsImage> findPageByNewsId(Integer newsId, Pageable pageable);

  NewsImage save(NewsImage newsImage);
}
