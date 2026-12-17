package com.nthn.tourflowbackend.modules.location.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.util.List;

public interface District extends CustomAuditable<Integer> {

  String getName();

  District setName(String name);

  List<Place> getPlaces();

  District setPlaces(List<Place> places);

  Province getProvince();

  District setProvince(Province province);
}
