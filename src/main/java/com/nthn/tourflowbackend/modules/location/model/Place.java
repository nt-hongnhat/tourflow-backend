package com.nthn.tourflowbackend.modules.location.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface Place extends CustomAuditable<Integer> {

  String getAddress();

  Place setAddress(String address);

  String getDescription();

  Place setDescription(String description);

  District getDistrict();

  Place setDistrict(District district);

  String getName();

  Place setName(String name);
}
