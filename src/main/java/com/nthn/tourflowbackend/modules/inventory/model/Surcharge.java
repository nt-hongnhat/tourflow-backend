package com.nthn.tourflowbackend.modules.inventory.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.math.BigDecimal;
import java.util.List;

public interface Surcharge extends CustomAuditable<Integer> {

  String getName();

  Surcharge setName(String name);

  List<TicketSurcharge> getTicketSurcharges();

  Surcharge setTicketSurcharges(List<TicketSurcharge> ticketSurcharges);

  BigDecimal getValue();

  Surcharge setValue(BigDecimal value);
}
