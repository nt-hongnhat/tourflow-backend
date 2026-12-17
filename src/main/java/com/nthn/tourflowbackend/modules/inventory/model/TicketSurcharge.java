package com.nthn.tourflowbackend.modules.inventory.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface TicketSurcharge extends CustomAuditable<TicketSurchargeId> {

  Surcharge getSurcharge();

  TicketSurcharge setSurcharge(Surcharge surcharge);

  TourTicket getTourTicket();

  TicketSurcharge setTourTicket(TourTicket tourTicket);
}
