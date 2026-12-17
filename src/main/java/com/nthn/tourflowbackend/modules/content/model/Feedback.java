package com.nthn.tourflowbackend.modules.content.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import java.math.BigDecimal;

public interface Feedback extends CustomAuditable<Integer> {

  Account getAccount();

  Feedback setAccount(Account account);

  String getContent();

  Feedback setContent(String content);

  BigDecimal getRating();

  Feedback setRating(BigDecimal rating);

  Tour getTour();

  Feedback setTour(Tour tour);
}
