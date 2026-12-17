package com.nthn.tourflowbackend.modules.location.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface District extends CustomAuditable<Integer> {

  String getName();

  District setName(String name);

  Province getProvince();

  District setProvince(Province province);
}
