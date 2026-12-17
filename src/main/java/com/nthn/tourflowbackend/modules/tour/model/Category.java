package com.nthn.tourflowbackend.modules.tour.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.util.List;

public interface Category extends CustomAuditable<Integer> {

  String getDescription();

  Category setDescription(String description);

  String getName();

  Category setName(String name);

  String getSlug();

  Category setSlug(String slug);

  List<TourGroup> getTourGroups();

  Category setTourGroups(List<TourGroup> tourGroups);
}
