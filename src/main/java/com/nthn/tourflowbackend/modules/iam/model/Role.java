package com.nthn.tourflowbackend.modules.iam.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface Role extends CustomAuditable<Integer> {

  String getCode();

  Role setCode(String code);

  String getDescription();

  Role setDescription(String description);

  String getName();

  Role setName(String name);
}
