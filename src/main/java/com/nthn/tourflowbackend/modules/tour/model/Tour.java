package com.nthn.tourflowbackend.modules.tour.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.location.model.Place;

public interface Tour extends CustomAuditable<Integer> {

  Boolean getActive();

  Tour setActive(Boolean active);

  Integer getDays();

  Tour setDays(Integer days);

  Place getDeparturePlace();

  Tour setDeparturePlace(Place departurePlace);

  String getDescription();

  Tour setDescription(String description);

  Place getDestinationPlace();

  Tour setDestinationPlace(Place destinationPlace);

  String getName();

  Tour setName(String name);

  Integer getNights();

  Tour setNights(Integer nights);

  TourGroup getTourGroup();

  Tour setTourGroup(TourGroup tourGroup);

  String getTransport();

  Tour setTransport(String transport);
}
