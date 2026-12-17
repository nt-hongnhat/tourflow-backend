package com.nthn.tourflowbackend.modules.location.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourDestination;
import java.util.List;

public interface Place extends CustomAuditable<Integer> {

  String getAddress();

  Place setAddress(String address);

  List<Tour> getDepartureTours();

  Place setDepartureTours(List<Tour> departureTours);

  List<Tour> getDestinationTours();

  Place setDestinationTours(List<Tour> destinationTours);

  String getDescription();

  Place setDescription(String description);

  District getDistrict();

  Place setDistrict(District district);

  String getName();

  Place setName(String name);

  List<PlaceImage> getPlaceImages();

  Place setPlaceImages(List<PlaceImage> placeImages);

  List<TourDestination> getTourDestinations();

  Place setTourDestinations(List<TourDestination> tourDestinations);
}
