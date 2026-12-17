package com.nthn.tourflowbackend.modules.inventory.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import java.time.LocalDate;
import java.util.List;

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

  List<TourTicket> getTourTickets();

  TourDeparture setTourTickets(List<TourTicket> tourTickets);

  Tour getTour();

  TourDeparture setTour(Tour tour);
}
