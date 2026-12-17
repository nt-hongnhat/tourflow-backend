package com.nthn.tourflowbackend.modules.tour.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.content.model.News;
import java.util.List;

public interface TourGroup extends CustomAuditable<Integer> {

  Category getCategory();

  TourGroup setCategory(Category category);

  List<News> getNews();

  TourGroup setNews(List<News> news);

  String getDescription();

  TourGroup setDescription(String description);

  String getName();

  TourGroup setName(String name);

  String getSlug();

  TourGroup setSlug(String slug);

  List<Tour> getTours();

  TourGroup setTours(List<Tour> tours);
}
