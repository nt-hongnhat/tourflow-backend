package com.nthn.tourflowbackend.modules.tour.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.location.model.Place;

public interface TourDestination extends CustomAuditable<TourDestinationId> {

  Place getPlace();

  TourDestination setPlace(Place place);

  Tour getTour();

  TourDestination setTour(Tour tour);

  Integer getVisitOrder();

  TourDestination setVisitOrder(Integer visitOrder);
}
