package com.nthn.tourflowbackend.modules.location.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface PlaceImage extends CustomAuditable<Integer> {

  String getImageUrl();

  PlaceImage setImageUrl(String imageUrl);

  Place getPlace();

  PlaceImage setPlace(Place place);

  Integer getSortOrder();

  PlaceImage setSortOrder(Integer sortOrder);
}
