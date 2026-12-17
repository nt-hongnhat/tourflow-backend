package com.nthn.tourflowbackend.modules.tour.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface TourSchedule extends CustomAuditable<Integer> {

  Integer getDayNumber();

  TourSchedule setDayNumber(Integer dayNumber);

  String getDescription();

  TourSchedule setDescription(String description);

  String getTitle();

  TourSchedule setTitle(String title);

  Tour getTour();

  TourSchedule setTour(Tour tour);
}
