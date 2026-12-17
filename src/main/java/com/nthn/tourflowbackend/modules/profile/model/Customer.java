package com.nthn.tourflowbackend.modules.profile.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import java.util.List;

public interface Customer extends CustomAuditable<Integer> {

  Account getAccount();

  Customer setAccount(Account account);

  Boolean getActive();

  Customer setActive(Boolean active);

  List<Booking> getBookings();

  Customer setBookings(List<Booking> bookings);

  String getAddress();

  Customer setAddress(String address);

  String getFullName();

  Customer setFullName(String fullName);

  String getGender();

  Customer setGender(String gender);

  String getIdCard();

  Customer setIdCard(String idCard);

  String getNationality();

  Customer setNationality(String nationality);

  String getPhone();

  Customer setPhone(String phone);
}
