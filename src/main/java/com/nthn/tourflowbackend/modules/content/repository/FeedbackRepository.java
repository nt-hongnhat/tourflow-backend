package com.nthn.tourflowbackend.modules.content.repository;

import com.nthn.tourflowbackend.modules.content.model.Feedback;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FeedbackRepository {

  void deleteById(Integer id);

  List<Feedback> findAllByAccountIdOrderByCreatedDateDesc(Integer accountId);

  List<Feedback> findAllByTourIdOrderByCreatedDateDesc(Integer tourId);

  Optional<Feedback> findById(Integer id);

  Page<Feedback> findPageByTourId(Integer tourId, Pageable pageable);

  Feedback save(Feedback feedback);
}
