package com.nthn.tourflowbackend.modules.content.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import java.util.List;

public interface News extends CustomAuditable<Integer> {

  Boolean getActive();

  News setActive(Boolean active);

  List<Comment> getComments();

  News setComments(List<Comment> comments);

  String getDescription();

  News setDescription(String description);

  Integer getLikes();

  News setLikes(Integer likes);

  String getTitle();

  News setTitle(String title);

  List<NewsImage> getImages();

  News setImages(List<NewsImage> images);

  TourGroup getTourGroup();

  News setTourGroup(TourGroup tourGroup);

  Integer getViews();

  News setViews(Integer views);
}
