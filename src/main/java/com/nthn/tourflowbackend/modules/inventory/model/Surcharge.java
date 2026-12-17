package com.nthn.tourflowbackend.modules.inventory.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.math.BigDecimal;

public interface Surcharge extends CustomAuditable<Integer> {

  String getName();

  Surcharge setName(String name);

  BigDecimal getValue();

  Surcharge setValue(BigDecimal value);
}
