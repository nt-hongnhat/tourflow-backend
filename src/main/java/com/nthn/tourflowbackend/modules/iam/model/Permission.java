package com.nthn.tourflowbackend.modules.iam.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface Permission extends CustomAuditable<Integer> {

  String getCode();

  Permission setCode(String code);

  String getDescription();

  Permission setDescription(String description);

  String getModule();

  Permission setModule(String module);

  String getName();

  Permission setName(String name);
}
