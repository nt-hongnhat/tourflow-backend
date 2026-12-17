package com.nthn.tourflowbackend.modules.inventory.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import java.math.BigDecimal;
import java.util.List;

public interface TourTicket extends CustomAuditable<Integer> {

  Agency getAgency();

  TourTicket setAgency(Agency agency);

  List<BookingDetail> getBookingDetails();

  TourTicket setBookingDetails(List<BookingDetail> bookingDetails);

  TourDeparture getDeparture();

  TourTicket setDeparture(TourDeparture departure);

  String getName();

  TourTicket setName(String name);

  String getPriceGroup();

  TourTicket setPriceGroup(String priceGroup);

  Integer getQuantity();

  TourTicket setQuantity(Integer quantity);

  List<TicketSurcharge> getTicketSurcharges();

  TourTicket setTicketSurcharges(List<TicketSurcharge> ticketSurcharges);

  BigDecimal getUnitPrice();

  TourTicket setUnitPrice(BigDecimal unitPrice);
}
