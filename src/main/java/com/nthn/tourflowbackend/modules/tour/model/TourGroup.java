package com.nthn.tourflowbackend.modules.tour.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface TourGroup extends CustomAuditable<Integer> {

  Category getCategory();

  TourGroup setCategory(Category category);

  String getDescription();

  TourGroup setDescription(String description);

  String getName();

  TourGroup setName(String name);

  String getSlug();

  TourGroup setSlug(String slug);
}
