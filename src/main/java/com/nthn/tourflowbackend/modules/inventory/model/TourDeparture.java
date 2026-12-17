package com.nthn.tourflowbackend.modules.inventory.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import java.time.LocalDate;

public interface TourDeparture extends CustomAuditable<Integer> {

  Integer getAvailableSlot();

  TourDeparture setAvailableSlot(Integer availableSlot);

  LocalDate getDepartureDate();

  TourDeparture setDepartureDate(LocalDate departureDate);

  Integer getMaxSlot();

  TourDeparture setMaxSlot(Integer maxSlot);

  LocalDate getReturnDate();

  TourDeparture setReturnDate(LocalDate returnDate);

  String getStatus();

  TourDeparture setStatus(String status);

  Tour getTour();

  TourDeparture setTour(Tour tour);
}
