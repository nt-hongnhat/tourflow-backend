package com.nthn.tourflowbackend.modules.tour.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.content.model.Feedback;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.location.model.Place;
import java.util.List;

public interface Tour extends CustomAuditable<Integer> {

  Boolean getActive();

  Tour setActive(Boolean active);

  List<TourDeparture> getDepartures();

  Tour setDepartures(List<TourDeparture> departures);

  Integer getDays();

  Tour setDays(Integer days);

  Place getDeparturePlace();

  Tour setDeparturePlace(Place departurePlace);

  String getDescription();

  Tour setDescription(String description);

  List<Feedback> getFeedbacks();

  Tour setFeedbacks(List<Feedback> feedbacks);

  Place getDestinationPlace();

  Tour setDestinationPlace(Place destinationPlace);

  String getName();

  Tour setName(String name);

  Integer getNights();

  Tour setNights(Integer nights);

  List<TourDestination> getTourDestinations();

  Tour setTourDestinations(List<TourDestination> tourDestinations);

  TourGroup getTourGroup();

  Tour setTourGroup(TourGroup tourGroup);

  List<TourImage> getTourImages();

  Tour setTourImages(List<TourImage> tourImages);

  List<TourSchedule> getTourSchedules();

  Tour setTourSchedules(List<TourSchedule> tourSchedules);

  String getTransport();

  Tour setTransport(String transport);
}
