package com.nthn.tourflowbackend.modules.booking.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.profile.model.Customer;
import java.time.LocalDateTime;

public interface Booking extends CustomAuditable<Integer> {

  LocalDateTime getBookingDate();

  Booking setBookingDate(LocalDateTime bookingDate);

  Customer getCustomer();

  Booking setCustomer(Customer customer);

  String getNote();

  Booking setNote(String note);

  String getPaymentStatus();

  Booking setPaymentStatus(String paymentStatus);
}
