package com.nthn.tourflowbackend.modules.content.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface NewsImage extends CustomAuditable<Integer> {

  String getImageUrl();

  NewsImage setImageUrl(String imageUrl);

  News getNews();

  NewsImage setNews(News news);

  Integer getSortOrder();

  NewsImage setSortOrder(Integer sortOrder);
}
