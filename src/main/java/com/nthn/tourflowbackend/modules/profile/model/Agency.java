package com.nthn.tourflowbackend.modules.profile.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import java.util.List;

public interface Agency extends CustomAuditable<Integer> {

  Boolean getActive();

  Agency setActive(Boolean active);

  List<AgencyEmployee> getAgencyEmployees();

  Agency setAgencyEmployees(List<AgencyEmployee> agencyEmployees);

  String getAddress();

  Agency setAddress(String address);

  String getName();

  Agency setName(String name);

  String getPhone();

  Agency setPhone(String phone);

  List<TourTicket> getTourTickets();

  Agency setTourTickets(List<TourTicket> tourTickets);
}
