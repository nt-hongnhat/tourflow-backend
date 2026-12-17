package com.nthn.tourflowbackend.modules.location.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.util.List;

public interface Province extends CustomAuditable<Integer> {

  String getName();

  Province setName(String name);

  List<District> getDistricts();

  Province setDistricts(List<District> districts);
}
