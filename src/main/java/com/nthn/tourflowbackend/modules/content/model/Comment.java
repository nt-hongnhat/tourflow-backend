package com.nthn.tourflowbackend.modules.content.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import java.math.BigDecimal;

public interface Comment extends CustomAuditable<Integer> {

  Account getAccount();

  Comment setAccount(Account account);

  String getContent();

  Comment setContent(String content);

  News getNews();

  Comment setNews(News news);

  BigDecimal getRating();

  Comment setRating(BigDecimal rating);
}
