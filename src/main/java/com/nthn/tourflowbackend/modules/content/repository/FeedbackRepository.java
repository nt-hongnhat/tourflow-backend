package com.nthn.tourflowbackend.modules.content.repository;

import com.nthn.tourflowbackend.modules.content.model.Feedback;
import java.util.List;
import java.util.Optional;

public interface FeedbackRepository {

  void deleteById(Integer id);

  List<Feedback> findAllByAccountIdOrderByCreatedDateDesc(Integer accountId);

  List<Feedback> findAllByTourIdOrderByCreatedDateDesc(Integer tourId);

  Optional<Feedback> findById(Integer id);

  Feedback save(Feedback feedback);
}
