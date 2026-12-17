package com.nthn.tourflowbackend.modules.location.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface Province extends CustomAuditable<Integer> {

  String getName();

  Province setName(String name);
}
