package com.nthn.tourflowbackend.modules.profile.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface Agency extends CustomAuditable<Integer> {

  Boolean getActive();

  Agency setActive(Boolean active);

  String getAddress();

  Agency setAddress(String address);

  String getName();

  Agency setName(String name);

  String getPhone();

  Agency setPhone(String phone);
}
