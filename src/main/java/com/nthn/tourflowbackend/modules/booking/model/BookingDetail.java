package com.nthn.tourflowbackend.modules.booking.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import java.math.BigDecimal;

public interface BookingDetail extends CustomAuditable<Integer> {

  Booking getBooking();

  BookingDetail setBooking(Booking booking);

  Integer getQuantity();

  BookingDetail setQuantity(Integer quantity);

  BigDecimal getSurchargeAmount();

  BookingDetail setSurchargeAmount(BigDecimal surchargeAmount);

  TourTicket getTourTicket();

  BookingDetail setTourTicket(TourTicket tourTicket);

  BigDecimal getUnitPrice();

  BookingDetail setUnitPrice(BigDecimal unitPrice);
}
