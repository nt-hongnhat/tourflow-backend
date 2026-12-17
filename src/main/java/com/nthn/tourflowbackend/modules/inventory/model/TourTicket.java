package com.nthn.tourflowbackend.modules.inventory.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import java.math.BigDecimal;

public interface TourTicket extends CustomAuditable<Integer> {

  Agency getAgency();

  TourTicket setAgency(Agency agency);

  TourDeparture getDeparture();

  TourTicket setDeparture(TourDeparture departure);

  String getName();

  TourTicket setName(String name);

  String getPriceGroup();

  TourTicket setPriceGroup(String priceGroup);

  Integer getQuantity();

  TourTicket setQuantity(Integer quantity);

  BigDecimal getUnitPrice();

  TourTicket setUnitPrice(BigDecimal unitPrice);
}
