package com.nthn.tourflowbackend.modules.tour.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface TourImage extends CustomAuditable<Integer> {

  String getImageUrl();

  TourImage setImageUrl(String imageUrl);

  Integer getSortOrder();

  TourImage setSortOrder(Integer sortOrder);

  Tour getTour();

  TourImage setTour(Tour tour);
}
